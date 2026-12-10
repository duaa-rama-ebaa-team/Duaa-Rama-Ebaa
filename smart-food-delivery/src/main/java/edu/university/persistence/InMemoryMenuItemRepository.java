package edu.university.persistence;
import edu.university.domain.MenuItem;
import edu.university.domain.Restaurant;
import java.util.ArrayList;
import java.util.List;

public class InMemoryMenuItemRepository implements MenuItemRepository {
    private List<MenuItem> MenuA = new ArrayList<MenuItem>();
    Restaurant O1 = new Restaurant("hala", 100, false);
    Restaurant O2 = new Restaurant("huda", 155, true);
    Restaurant O3 = new Restaurant("hani", 77, true);

    public InMemoryMenuItemRepository() {
        MenuA.add(new MenuItem(10, "shrouq", "sushi", 100.1, O1, true));
        MenuA.add(new MenuItem(18, "salma", "pizza", 88.8, O2, false));
        MenuA.add(new MenuItem(77, "salem", "burger", 78.3, O3, true));
    }

    @Override
    public List<MenuItem> FindMenu() {
        return MenuA;
    }
}


