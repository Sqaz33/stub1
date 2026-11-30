package ru.practice.processingstub.controller;

import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ru.practice.processingstub.model.CheckAccountResponse;
import ru.practice.processingstub.service.ProcessingService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Slf4j 
@RestController 
@RequiredArgsConstructor 
public class ProcessingController {
  private final ProcessingService processingService;

  @Operation(summary = "Проверить задолжность клиента")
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
}
