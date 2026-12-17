package edu.university.domain;

import edu.university.order.ExpressOrder;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExpressOrderTest {

    private final MenuItem burger = new MenuItem(
            1, "Burger", "Food", 50, new Restaurant("Test", 1, true), true);

    private final List<OrderItem> items =
            Arrays.asList(new OrderItem(burger, 2));

    @Test
    void expressOrderStoresCorrectValues() {
        ExpressOrder order = new ExpressOrder(1, Status.Pending, items);

        assertEquals(1, order.getIdOrder());
        assertEquals(Status.Pending, order.getStu());
        assertEquals(100.0, order.getItemsTotal(), 0.001);
    }

    @Test
    void expressOrderAddsDeliveryFee() {
        ExpressOrder order = new ExpressOrder(2, Status.Confirmed, items);

        assertEquals(120.0, order.getTotalWithDeliveryFee(), 0.001);
    }

    @Test
    void expressOrderWithZeroTotal() {
        ExpressOrder order = new ExpressOrder(
                3, Status.Pending, Collections.<OrderItem>emptyList());

        assertEquals(20.0, order.getTotalWithDeliveryFee(), 0.001);
    }
}