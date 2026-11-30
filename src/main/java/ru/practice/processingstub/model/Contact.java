package ru.practice.processingstub.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Contact {
  private String name;
  private List<String> telecom;
}
