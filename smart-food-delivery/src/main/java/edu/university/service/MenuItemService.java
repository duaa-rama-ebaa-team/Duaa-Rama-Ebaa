
package edu.university.service;

import edu.university.domain.MenuItem;
import edu.university.persistence.MenuItemRepository;

import java.util.ArrayList;
import java.util.List;

public class MenuItemService {

    private final MenuItemRepository findByMenu;

    public MenuItemService(MenuItemRepository findByMenu) {
        this.findByMenu = findByMenu;
    }

    public List<MenuItem> fMenu(boolean isAvailable, double price) {

        List<MenuItem> result = new ArrayList<>();
        List<MenuItem> menu = findByMenu.FindMenu();

        for (int i = 0; i < menu.size(); i++) {
            if (menu.get(i).getIsAvailable() == isAvailable
                    && menu.get(i).getPrice() <= price) {
                result.add(menu.get(i));
            }
        }

        return result;
    }
}
