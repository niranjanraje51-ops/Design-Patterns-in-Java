package org.Strategy.Payment;

import java.util.List;

public interface BankStrategy {

    void validateAccount(String account);

    boolean makePayment(Double amount);

    List<String> makeEnquiry(String account);
}
