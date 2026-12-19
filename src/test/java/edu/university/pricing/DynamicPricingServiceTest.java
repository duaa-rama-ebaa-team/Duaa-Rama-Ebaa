package edu.university.pricing;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DynamicPricingServiceTest {
    @Test
    void appliesAllPricingStrategies() {
        DynamicPricingService service =
                new DynamicPricingService(new NormalPricingStrategy());
        assertEquals(100, service.calculateFinalPrice(100), 0.001);

        service.setStrategy(new PeakHourPricingStrategy(20));
        assertEquals(120, service.calculateFinalPrice(100), 0.001);

        service.setStrategy(new ExpressPricingStrategy(10));
        assertEquals(110, service.calculateFinalPrice(100), 0.001);

        service.setStrategy(new PromotionalPricingStrategy(15));
        assertEquals(85, service.calculateFinalPrice(100), 0.001);
    }

    @Test
    void rejectsInvalidStrategyParametersAndPrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new PeakHourPricingStrategy(101));
        assertThrows(IllegalArgumentException.class,
                () -> new PromotionalPricingStrategy(-1));
        assertThrows(IllegalArgumentException.class,
                () -> new ExpressPricingStrategy(-1));
        assertThrows(IllegalArgumentException.class,
                () -> new DynamicPricingService(null));
        assertThrows(IllegalArgumentException.class,
                () -> new NormalPricingStrategy().calculatePrice(Double.NaN));
    }
}
