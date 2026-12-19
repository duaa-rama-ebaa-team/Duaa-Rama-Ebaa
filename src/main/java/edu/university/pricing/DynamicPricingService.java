package edu.university.pricing;


public class DynamicPricingService {
    private PricingStrategy strategy;

    public DynamicPricingService(PricingStrategy strategy) {
        setStrategy(strategy);
    }

    public void setStrategy(PricingStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Pricing strategy cannot be null.");
        }
        this.strategy = strategy;
    }

    public double calculateFinalPrice(double originalPrice) {
        return strategy.calculatePrice(originalPrice);
    }
}
