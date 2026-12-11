package org.Strategy.Payment;

import java.util.List;

public class BankContext {
    private final BankStrategy bankStrategy;

    public BankContext(BankStrategy bankStrategy) {
        this.bankStrategy = bankStrategy;
    }

    void validateAccount(String account){
        bankStrategy.validateAccount(account);
    }

    boolean makePayment(Double amount){
        return bankStrategy.makePayment(amount);
    }

    List<String> makeEnquiry(String account){
        return bankStrategy.makeEnquiry(account);
    }
}
