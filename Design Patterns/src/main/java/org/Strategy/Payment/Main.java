package org.Strategy.Payment;

public class Main {
    public static void main(String[] args) {


        BankContext bankContext = new BankContext(new IndusIndBank());

        bankContext.validateAccount("ABC12345");
        bankContext.makePayment(300.00);
        bankContext.makeEnquiry("ABC12345");


        bankContext = new BankContext(new YesBank());

        bankContext.validateAccount("ABC12345");
        bankContext.makePayment(300.00);
        bankContext.makeEnquiry("ABC12345");


        bankContext = new BankContext(new CanaraBank());

        bankContext.validateAccount("ABC12345");
        bankContext.makePayment(300.00);
        bankContext.makeEnquiry("ABC12345");


    }
}
