
package edu.university.service;

import edu.university.domain.Restaurant;
import edu.university.persistence.RestaurantRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RestaurantServiceTest {

    private RestaurantService restaurantService;

    @BeforeEach
    void setUp() {
        RestaurantRepository repository = () -> Arrays.asList(
                new Restaurant("Sushi", 15, true),
                new Restaurant("Pizza", 17, false),
                new Restaurant("Pasta", 18, true)
        );

        restaurantService = new RestaurantService(repository);
    }

    @Test
    void testFindOpenRestaurants() {
        List<Restaurant> result = restaurantService.find(true);

        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(Restaurant::getIsOpen));
    }

    @Test
    void testFindClosedRestaurants() {
        List<Restaurant> result = restaurantService.find(false);

        assertEquals(1, result.size());
        assertFalse(result.get(0).getIsOpen());
    }

    @Test
    void testFindWhenNoRestaurantsExist() {
        RestaurantRepository repository = Collections::emptyList;
        RestaurantService service = new RestaurantService(repository);

        assertTrue(service.find(true).isEmpty());
    }

    @Test
    void testFindWhenAllRestaurantsAreClosed() {
        RestaurantRepository repository = () -> Arrays.asList(
                new Restaurant("Pizza", 20, false)
        );

        RestaurantService service = new RestaurantService(repository);

        assertTrue(service.find(true).isEmpty());
    }
}
