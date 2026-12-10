package edu.university.service;
import edu.university.persistence.InMemoryMenuItemRepository;
import edu.university.domain.MenuItem;

import java.util.ArrayList;
import java.util.List;

public class MenuItemService {
    private final InMemoryMenuItemRepository findByMenu;

    public MenuItemService(InMemoryMenuItemRepository findByMenu) {
        this.findByMenu = findByMenu;

    }

    public List<MenuItem> fMenu( boolean isAvailable ,double price) {
            List<MenuItem> List3 = new ArrayList<MenuItem>();
            List<MenuItem> fMenu = findByMenu.FindMenu();
            {
                for (int i = 0; i < fMenu.size(); i++) {
                    if (fMenu.get(i).getIsAvailable() == isAvailable) {
                        List3.add(fMenu.get(i));
                        System.out.println(fMenu.get(i).getPrice());

                    }
                }

                return List3;

    }
    }}




