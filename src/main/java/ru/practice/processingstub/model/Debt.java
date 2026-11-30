package ru.practice.processingstub.model;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data 
@AllArgsConstructor 
public class Debt {
  private BigDecimal sum;
  private String description;
}
