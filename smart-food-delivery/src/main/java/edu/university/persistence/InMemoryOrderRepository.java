package edu.university.persistence;

import edu.university.domain.Order;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * In-memory implementation of {@link OrderRepository}.
 * <p>
 * This class stores orders in a list in memory.
 * It is used for testing and for simple runs without a database.
 * All orders are lost when the application stops.
 * </p>
 *
 * @author Abaa Ghanem
 * @version 1.0
 */
public class InMemoryOrderRepository implements OrderRepository {

    /** List of orders stored in memory. */
    private List<Order> orders = new ArrayList<Order>();

    /**
     * Creates an empty in-memory order repository.
     */
    public InMemoryOrderRepository() {
    }

    /**
     * Adds a new order to the repository.
     *
     * @param order the order to add
     */
    @Override
    public void add(Order order) {
        orders.add(order);
    }

    /**
     * Finds an order by its id.
     *
     * @param id the id of the order to find
     * @return an {@link Optional} containing the order if found,
     *         or an empty {@link Optional} if not found
     */
    @Override
    public Optional<Order> findById(int id) {
        for (Order order : orders) {
            if (order.getIdOrder() == id) {
                return Optional.of(order);
            }
        }
        return Optional.empty();
    }
}
