package edu.university.cost;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DeliveryCostServiceTest {
    @Test
    void calculatesBasePlusDistanceFee() {
        DeliveryCostService service =
                new DeliveryCostService(new DistanceBasedDeliveryCostStrategy(5, 1.5));
        assertEquals(20, service.calculateDeliveryCost(10), 0.001);
    }

    @Test
    void rejectsInvalidDistanceAndFees() {
        DeliveryCostService service =
                new DeliveryCostService(new DistanceBasedDeliveryCostStrategy(5, 1.5));
        assertThrows(IllegalArgumentException.class,
                () -> service.calculateDeliveryCost(0));
        assertThrows(IllegalArgumentException.class,
                () -> new DistanceBasedDeliveryCostStrategy(-1, 1));
        assertThrows(IllegalArgumentException.class,
                () -> new DeliveryCostService(null));
    }
}
