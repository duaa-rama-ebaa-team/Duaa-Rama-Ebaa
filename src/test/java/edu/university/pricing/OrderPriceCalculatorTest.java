package edu.university.pricing;

import edu.university.cost.DeliveryCostService;
import edu.university.cost.DistanceBasedDeliveryCostStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderPriceCalculatorTest {

    private OrderPriceCalculator calculator(PricingStrategy strategy) {
        return new OrderPriceCalculator(
                new DeliveryCostService(new DistanceBasedDeliveryCostStrategy(5, 1.5)),
                new DynamicPricingService(strategy));
    }

    @Test
    void finalBillIsFoodPlusDeliveryThenPricingStrategy() {
        assertEquals(120, calculator(new NormalPricingStrategy()).calculateFinalBill(100, 10), 0.001);
        assertEquals(144, calculator(new PeakHourPricingStrategy(20)).calculateFinalBill(100, 10), 0.001);
    }

    @Test
    void rejectsInvalidInput() {
        OrderPriceCalculator calc = calculator(new NormalPricingStrategy());
        assertThrows(IllegalArgumentException.class, () -> calc.calculateFinalBill(-1, 10));
        assertThrows(IllegalArgumentException.class, () -> calc.calculateFinalBill(Double.NaN, 10));
        assertThrows(IllegalArgumentException.class, () -> calc.calculateFinalBill(100, 0));
    }

    @Test
    void rejectsNullServices() {
        DeliveryCostService cost = new DeliveryCostService(new DistanceBasedDeliveryCostStrategy(1, 1));
        DynamicPricingService pricing = new DynamicPricingService(new NormalPricingStrategy());
        assertThrows(IllegalArgumentException.class, () -> new OrderPriceCalculator(null, pricing));
        assertThrows(IllegalArgumentException.class, () -> new OrderPriceCalculator(cost, null));
    }

    @Test
    void normalStrategyRejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> new NormalPricingStrategy().calculatePrice(-5));
        assertThrows(IllegalArgumentException.class, () -> new DynamicPricingService(new NormalPricingStrategy()).setStrategy(null));
    }
}
