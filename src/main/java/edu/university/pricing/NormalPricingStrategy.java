package edu.university.pricing;


public class NormalPricingStrategy implements PricingStrategy {
    @Override
    public double calculatePrice(double originalPrice) {
        validatePrice(originalPrice);
        return round(originalPrice);
    }

    protected void validatePrice(double price) {
        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("Price must be finite and non-negative.");
        }
    }

    protected double round(double price) {
        return Math.round(price * 100.0) / 100.0;
    }
}
