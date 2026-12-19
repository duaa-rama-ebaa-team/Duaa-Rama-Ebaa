package edu.university.pricing;


public class ExpressPricingStrategy extends NormalPricingStrategy {
    private final double expressFee;

    public ExpressPricingStrategy(double expressFee) {
        if (!Double.isFinite(expressFee) || expressFee < 0) {
            throw new IllegalArgumentException("Express fee must be finite and non-negative.");
        }
        this.expressFee = expressFee;
    }

    @Override
    public double calculatePrice(double originalPrice) {
        validatePrice(originalPrice);
        return round(originalPrice + expressFee);
    }
}
