package edu.university.pricing;


public class PeakHourPricingStrategy extends NormalPricingStrategy {
    private final double increasePercentage;

    public PeakHourPricingStrategy(double increasePercentage) {
        if (!Double.isFinite(increasePercentage)
                || increasePercentage < 0 || increasePercentage > 100) {
            throw new IllegalArgumentException("Peak increase must be between 0 and 100.");
        }
        this.increasePercentage = increasePercentage;
    }

    @Override
    public double calculatePrice(double originalPrice) {
        validatePrice(originalPrice);
        return round(originalPrice * (1.0 + increasePercentage / 100.0));
    }
}
