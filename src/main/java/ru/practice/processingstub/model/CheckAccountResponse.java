package ru.practice.processingstub.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data 
@AllArgsConstructor 
public class CheckAccountResponse {
  private String account;
  @JsonProperty("vip-client")
  private boolean vipClient;
  private boolean blocked;
  private String inn;
  private List<Debt> debt;
}
