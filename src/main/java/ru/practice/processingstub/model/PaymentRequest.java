package ru.practice.processingstub.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PaymentRequest {
  @NotBlank
  @JsonProperty("transaction_id")
  private String transactionId;

  @NotNull
  private BigDecimal sum;

  @NotNull
  @JsonProperty("need_processing")
  private Boolean needProcessing;
}
