package org.Strategy.TaxiFare;

public class FareCalculationService {

    private final TaxiFareCalculationStrategy fareCalculationStrategy;

    public FareCalculationService(TaxiFareCalculationStrategy fareCalculationStrategy) {
        this.fareCalculationStrategy = fareCalculationStrategy;
    }

    public double calculateFare(Integer distance){
        return fareCalculationStrategy.calculateTaxiFare(distance);
    }
}
