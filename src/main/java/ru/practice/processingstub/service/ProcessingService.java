package ru.practice.processingstub.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import ru.practice.processingstub.model.CheckAccountResponse;
import ru.practice.processingstub.model.Debt;

@Service 
public class ProcessingService {
  public CheckAccountResponse checkAccount(String acc, int days) {
    List<Debt> debts = new ArrayList<>();

    for (int i = 0; i < days; i++) {
      boolean parking = i % 2 == 0;
      debts.add(new Debt(
        BigDecimal.valueOf(parking ? 1000 : 3000),
        parking ? "parking" : "gkh"
      ));
    }

    int lastDigit = acc.charAt(acc.length() - 1) - '0';
    boolean vipClient = lastDigit % 2 == 1;

    return new CheckAccountResponse(
      acc, 
      vipClient, 
      vipClient, 
      acc + "111", 
      debts
    );
  }
}
