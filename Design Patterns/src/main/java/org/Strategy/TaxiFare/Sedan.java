package org.Strategy.TaxiFare;

public class Sedan implements TaxiFareCalculationStrategy{
    @Override
    public double calculateTaxiFare(Integer distance) {
        return 0;
    }
}
