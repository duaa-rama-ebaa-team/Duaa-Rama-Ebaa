package edu.university.pricing;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import edu.university.cost.DeliveryCostService;

class DynamicPricingServiceTest {

    @Test
    void appliesAllPricingStrategies() {
        DynamicPricingService service =
                new DynamicPricingService(new NormalPricingStrategy());
        assertEquals(100.0, service.calculateFinalPrice(100.0), 0.001);

        service.setStrategy(new PeakHourPricingStrategy(20.0));
        assertEquals(120.0, service.calculateFinalPrice(100.0), 0.001);

        service.setStrategy(new ExpressPricingStrategy(10.0));
        assertEquals(110.0, service.calculateFinalPrice(100.0), 0.001);

        service.setStrategy(new PromotionalPricingStrategy(15.0));
        assertEquals(85.0, service.calculateFinalPrice(100.0), 0.001);
    }

    @Test
    void orderPriceCalculatorComputesFinalBillAndValidatesInputs() {
        DeliveryCostService deliveryCostService = mock(DeliveryCostService.class);
        when(deliveryCostService.calculateDeliveryCost(5.0)).thenReturn(15.0);

        DynamicPricingService pricingService =
                new DynamicPricingService(new NormalPricingStrategy());
        OrderPriceCalculator calculator =
                new OrderPriceCalculator(deliveryCostService, pricingService);

        assertEquals(65.0, calculator.calculateFinalBill(50.0, 5.0), 0.001);
        verify(deliveryCostService).calculateDeliveryCost(5.0);

        assertThrows(IllegalArgumentException.class,
                () -> new OrderPriceCalculator(null, pricingService));
        assertThrows(IllegalArgumentException.class,
                () -> new OrderPriceCalculator(deliveryCostService, null));
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateFinalBill(-1.0, 5.0));
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateFinalBill(Double.NaN, 5.0));
    }

    @Test
    void rejectsInvalidStrategyParametersAndPrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new PeakHourPricingStrategy(-1.0));
        assertThrows(IllegalArgumentException.class,
                () -> new PeakHourPricingStrategy(101.0));
        assertThrows(IllegalArgumentException.class,
                () -> new PeakHourPricingStrategy(Double.NaN));

        assertThrows(IllegalArgumentException.class,
                () -> new PromotionalPricingStrategy(-1.0));
        assertThrows(IllegalArgumentException.class,
                () -> new PromotionalPricingStrategy(101.0));
        assertThrows(IllegalArgumentException.class,
                () -> new PromotionalPricingStrategy(Double.NaN));

        assertThrows(IllegalArgumentException.class,
                () -> new ExpressPricingStrategy(-1.0));
        assertThrows(IllegalArgumentException.class,
                () -> new ExpressPricingStrategy(Double.NaN));

        assertThrows(IllegalArgumentException.class,
                () -> new DynamicPricingService(null));
        assertThrows(IllegalArgumentException.class,
                () -> new NormalPricingStrategy().calculatePrice(-5.0));
        assertThrows(IllegalArgumentException.class,
                () -> new NormalPricingStrategy().calculatePrice(Double.NaN));
    }
}
