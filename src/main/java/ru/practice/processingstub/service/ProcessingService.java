package ru.practice.processingstub.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import ru.practice.processingstub.model.CheckAccountResponse;
import ru.practice.processingstub.model.Contact;
import ru.practice.processingstub.model.Debt;
import ru.practice.processingstub.model.PaymentRequest;
import ru.practice.processingstub.model.PaymentResponse;

@Service 
public class ProcessingService {
  private static final String TELECOM_CHARACTERS =
    "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

  @Value("${stub.delete-delay-seconds}")
  private long deleteDelaySeconds;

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
      false,
      acc + "111", 
      debts
    );
  }

  public PaymentResponse payment(PaymentRequest request, String bankCode) {
    int telecomCount = bankCode.chars().map(character -> character - '0').sum();
    List<String> telecom = new ArrayList<>(telecomCount);

    for (int i = 0; i < telecomCount; i++) {
      StringBuilder value = new StringBuilder(8);
      for (int j = 0; j < 8; j++) {
        value.append(TELECOM_CHARACTERS.charAt(
          ThreadLocalRandom.current().nextInt(TELECOM_CHARACTERS.length())
        ));
      }
      telecom.add(value.toString());
    }

    return new PaymentResponse(
      request.getTransactionId(),
      "2345678997",
      "accepted",
      List.of(new Contact("HL pay company", telecom))
    );
  }

  public String clearTransaction(String id) throws InterruptedException {
    TimeUnit.SECONDS.sleep(deleteDelaySeconds);
    return "deleted success";
  }
}
