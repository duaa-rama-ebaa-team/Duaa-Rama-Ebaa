package edu.university.domain;

import edu.university.order.StandardOrder;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StandardOrderTest {

    private final MenuItem burger = new MenuItem(
            1, "Burger", "Food", 50, new Restaurant("Test", 1, true), true);

    private final List<OrderItem> items =
            Arrays.asList(new OrderItem(burger, 2));

    @Test
    void standardOrderStoresCorrectValues() {
        StandardOrder order = new StandardOrder(1, Status.Pending, items);

        assertEquals(1, order.getIdOrder());
        assertEquals(Status.Pending, order.getStu());
        assertEquals(1, order.getOrdercust().size());
    }

    @Test
    void standardOrderStatusCanBeChanged() {
        StandardOrder order = new StandardOrder(2, Status.Pending, items);

        order.setStatus(Status.Confirmed);

        assertEquals(Status.Confirmed, order.getStu());
    }
}