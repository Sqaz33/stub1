package ru.practice.processingstub.controller;

import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ru.practice.processingstub.model.CheckAccountResponse;
import ru.practice.processingstub.model.PaymentRequest;
import ru.practice.processingstub.model.PaymentResponse;
import ru.practice.processingstub.service.ProcessingService;

import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;


@Slf4j 
@RestController 
@RequiredArgsConstructor 
public class ProcessingController {
  private final ProcessingService processingService;

  @Operation(summary = "Проверить задолженность клиента")
  @ApiResponse(responseCode = "202", description = "Информация о задолженностях")
  @GetMapping("/v2/checkAccount")
  public ResponseEntity<CheckAccountResponse> checkAccount(
    @RequestParam("acc") 
    @Pattern(regexp = "[0-9]+") String acc,

    @RequestParam("days")
    @Min(0) int days
  ) {
    log.info("GET /v2/checkAccount acc={} days={}", acc, days);

    CheckAccountResponse response = 
      processingService.checkAccount(acc, days);
    return ResponseEntity.accepted().body(response);
  }

  @Operation(summary = "Подтвердить платеж")
  @ApiResponse(responseCode = "200", description = "Платеж принят",
    headers = @Header(name = "ProcessingTIme", description = "Время ответа: dd-MM-yyyy HH:mm:ss",
      schema = @Schema(type = "string", example = "30-11-2026 18:00:00")))
  @PostMapping(value = "/v2/payment/", consumes = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<PaymentResponse> payment(
    @RequestHeader("BankCode")
    @Pattern(regexp = "[0-9]+") String bankCode,
    @Valid @RequestBody PaymentRequest request
  ) {
    log.info("POST /v2/payment/ transaction_id={} BankCode={}",
      request.getTransactionId(), bankCode);

    PaymentResponse response = processingService.payment(request, bankCode);
    String processingTime = LocalDateTime.now()
      .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

    return ResponseEntity.ok()
      .header("ProcessingTIme", processingTime)
      .body(response);
  }

  @Operation(summary = "Удалить транзакцию процессинга")
  @ApiResponse(responseCode = "100", description = "deleted success")
  @DeleteMapping(value = "/v1/transactions/cleare/{id}",
    produces = MediaType.TEXT_PLAIN_VALUE)
  public ResponseEntity<String> clearTransaction(@PathVariable("id") String id)
      throws InterruptedException {
    log.info("DELETE /v1/transactions/cleare/{}", id);
    String response = processingService.clearTransaction(id);
    return ResponseEntity.status(100)
      .contentType(MediaType.TEXT_PLAIN)
      .body(response);
  }
}
