package ru.practice.processingstub.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentResponse {
  @JsonProperty("transaction_id")
  private String transactionId;

  @JsonProperty("bank_bik")
  private String bankBik;

  private String status;
  private List<Contact> contact;
}
