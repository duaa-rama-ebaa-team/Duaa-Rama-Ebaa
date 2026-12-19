
package edu.university.service;

import edu.university.domain.MenuItem;
import edu.university.persistence.InMemoryMenuItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MenuItemServiceTest {

    private MenuItemService menuItemService;

    @BeforeEach
    void setUp() {
        InMemoryMenuItemRepository repository =
                new InMemoryMenuItemRepository();

        menuItemService = new MenuItemService(repository);
    }

    @Test
    void testFindAvailableMenuItems() {

        List<MenuItem> result = menuItemService.fMenu(true, 101);

        assertEquals(2, result.size());

        for (MenuItem item : result) {
            assertTrue(item.getIsAvailable());
        }
    }

    @Test
    void testFindUnavailableMenuItems() {

        List<MenuItem> result = menuItemService.fMenu(false, 101);

        assertEquals(1, result.size());

        for (MenuItem item : result) {
            assertFalse(item.getIsAvailable());
        }
    }

    @Test
    void testAvailableMenuItemsHaveValidPrices() {

        List<MenuItem> result = menuItemService.fMenu(true, 100);

        for (MenuItem item : result) {
            assertTrue(item.getPrice() > 0);
        }
    }
}
