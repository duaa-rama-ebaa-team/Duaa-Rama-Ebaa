package edu.university.persistence;

import edu.university.domain.Order;
import edu.university.domain.OrderStatus;
import edu.university.domain.Role;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryRepositoriesTest {

    @Test
    void orderRepositoryFindsStoredOrders() {
        InMemoryOrderRepository repository = new InMemoryOrderRepository();
        repository.add(new Order(1, OrderStatus.PENDING, 10));

        assertTrue(repository.findById(1).isPresent());
        assertFalse(repository.findById(2).isPresent());
    }

    @Test
    void restaurantRepositoryHasSampleData() {
        assertEquals(3, new InMemoryRestaurantRepository().findAll().size());
    }

    @Test
    void menuRepositoryHasSampleData() {
        assertEquals(3, new InMemoryMenuItemRepository().FindMenu().size());
    }

    @Test
    void userRepositoryFindsByUsername() {
        InMemoryUserRepository repository = new InMemoryUserRepository();

        assertEquals(Role.Manager, repository.findByUsername("manager").get().getRole());
        assertEquals(Role.Customer, repository.findByUsername("yasmen").get().getRole());
        assertFalse(repository.findByUsername("nobody").isPresent());
    }
}
