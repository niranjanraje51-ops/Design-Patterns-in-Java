package org.Strategy.Payment;

import java.util.List;

public class IndusIndBank implements BankStrategy{
    @Override
    public void validateAccount(String account) {

    }

    @Override
    public boolean makePayment(Double amount) {
        return false;
    }

    @Override
    public List<String> makeEnquiry(String account) {
        return null;
    }
}
