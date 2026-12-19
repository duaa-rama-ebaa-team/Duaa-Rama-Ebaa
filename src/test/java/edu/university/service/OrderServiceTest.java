
package edu.university.service;

import edu.university.domain.*;
import edu.university.persistence.InMemoryOrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private OrderService orderService;
    private MenuItem availableItem;
    private MenuItem unavailableItem;

    @BeforeEach
    void setUp() {
        InMemoryOrderRepository repository =
                new InMemoryOrderRepository();

        orderService = new OrderService(repository);

        Restaurant restaurant =
                new Restaurant("Test Restaurant", 1, true);

        availableItem = new MenuItem(
                1, "Pizza", "Food", 50, restaurant, true
        );

        unavailableItem = new MenuItem(
                2, "Burger", "Food", 30, restaurant, false
        );
    }

    @Test
    void testCalculateTotal() {
        List<OrderItem> items = Arrays.asList(
                new OrderItem(availableItem, 2),
                new OrderItem(unavailableItem, 1)
        );

        assertEquals(130.0, orderService.calculateTotal(items), 0.001);
    }

    @Test
    void testPlaceOrderSuccessfully() {
        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(availableItem, 2));

        Order order = orderService.placeOrder(10, items);

        assertNotNull(order);
        assertEquals(10, order.getIdOrder());
        assertEquals(OrderStatus.PENDING, order.getStu());
    }

    @Test
    void testPlaceOrderWithEmptyItems() {
        List<OrderItem> items = new ArrayList<>();

        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.placeOrder(11, items)
        );
    }

    @Test
    void testPlaceOrderWithNullItems() {
        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.placeOrder(12, null)
        );
    }

    @Test
    void testPlaceOrderWithZeroQuantity() {
        List<OrderItem> items = Arrays.asList(
                new OrderItem(availableItem, 0)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.placeOrder(13, items)
        );
    }

    @Test
    void testPlaceOrderWithNegativeQuantity() {
        List<OrderItem> items = Arrays.asList(
                new OrderItem(availableItem, -2)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.placeOrder(14, items)
        );
    }

    @Test
    void testPlaceOrderWithUnavailableItem() {
        List<OrderItem> items = Arrays.asList(
                new OrderItem(unavailableItem, 1)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.placeOrder(15, items)
        );
    }


    @Test
    void testPlaceOrderWithNullOrderItem() {
        List<OrderItem> items = Arrays.asList(
                (OrderItem) null
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.placeOrder(16, items)
        );
    }

    @Test
    void testPlaceOrderWithNullMenuItem() {
        List<OrderItem> items = Arrays.asList(
                new OrderItem(null, 1)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.placeOrder(17, items)
        );
    }

    @Test
    void testCalculateTotalWithNullItems() {
        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.calculateTotal(null)
        );
    }

    @Test
    void testOrderServiceWithNullRepository() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new OrderService(null)
        );
    }



}
