package org.Strategy.TaxiFare;

public class main {
    public static void main(String[] args) {
        FareCalculationService fareCalculationService = new FareCalculationService(new Mini());
        fareCalculationService.calculateFare(20);

        fareCalculationService = new FareCalculationService(new Sedan());
        fareCalculationService.calculateFare(20);
    }
}
