package edu.university.presentation;

import edu.university.domain.OrderItem;
import edu.university.persistence.InMemoryMenuItemRepository;
import edu.university.persistence.InMemoryOrderRepository;
import edu.university.persistence.InMemoryRestaurantRepository;
import edu.university.persistence.InMemoryUserRepository;
import edu.university.service.AuthService;
import edu.university.service.MenuItemService;
import edu.university.service.OrderService;
import edu.university.service.RestaurantService;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());
    private static final String DEMO_USERNAME = "yasmen";
    private static final String DEMO_PASSWORD = "01589Eb@u";
    private static final int DEMO_MAX_PRICE = 100;
    private static final int DEMO_QUANTITY = 2;

    private Main() {
    }

    public static void main(String[] args) {
        InMemoryUserRepository userRepository = new InMemoryUserRepository();
        AuthService authService = new AuthService(userRepository);
        LOGGER.info(() -> "Login result: " + authService.login(DEMO_USERNAME, DEMO_PASSWORD));

        InMemoryRestaurantRepository restaurantRepository = new InMemoryRestaurantRepository();
        RestaurantService restaurantService = new RestaurantService(restaurantRepository);
        LOGGER.info(() -> "Open restaurants: " + restaurantService.find(true));
        LOGGER.info(() -> "Closed restaurants: " + restaurantService.find(false));

        InMemoryMenuItemRepository menuItemRepository = new InMemoryMenuItemRepository();
        MenuItemService menuItemService = new MenuItemService(menuItemRepository);
        LOGGER.info(() -> "Available menu: " + menuItemService.fMenu(true, DEMO_MAX_PRICE));
        LOGGER.info(() -> "Unavailable menu: " + menuItemService.fMenu(false, DEMO_MAX_PRICE));

        List<OrderItem> orderItems = new ArrayList<>();
        OrderService orderService = new OrderService(new InMemoryOrderRepository());
        orderItems.add(new OrderItem(menuItemRepository.FindMenu().get(0), DEMO_QUANTITY));
        LOGGER.info(() -> "Order total: " + orderService.calculateTotal(orderItems));
    }
}
