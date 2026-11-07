package delivery.pricing;

/**
 * Applies a percentage discount to the supplied amount.
 */
public class PromotionalPricingStrategy extends NormalPricingStrategy {
    private final double discountPercentage;

    public PromotionalPricingStrategy(double discountPercentage) {
        if (!Double.isFinite(discountPercentage)
                || discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100.");
        }
        this.discountPercentage = discountPercentage;
    }

    @Override
    public double calculatePrice(double originalPrice) {
        validatePrice(originalPrice);
        return round(originalPrice * (1.0 - discountPercentage / 100.0));
    }
}
