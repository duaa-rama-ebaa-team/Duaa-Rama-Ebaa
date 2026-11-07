package delivery.pricing;

import delivery.cost.DeliveryCostService;

/**
 * Combines food subtotal, delivery fee, and the selected pricing strategy.
 */
public class OrderPriceCalculator {
    private final DeliveryCostService deliveryCostService;
    private final DynamicPricingService pricingService;

    public OrderPriceCalculator(DeliveryCostService deliveryCostService,
                                DynamicPricingService pricingService) {
        if (deliveryCostService == null || pricingService == null) {
            throw new IllegalArgumentException("Pricing services cannot be null.");
        }
        this.deliveryCostService = deliveryCostService;
        this.pricingService = pricingService;
    }

    public double calculateFinalBill(double foodSubtotal, double deliveryDistanceKm) {
        if (!Double.isFinite(foodSubtotal) || foodSubtotal < 0) {
            throw new IllegalArgumentException("Food subtotal must be finite and non-negative.");
        }
        double deliveryFee = deliveryCostService.calculateDeliveryCost(deliveryDistanceKm);
        return pricingService.calculateFinalPrice(foodSubtotal + deliveryFee);
    }
}
