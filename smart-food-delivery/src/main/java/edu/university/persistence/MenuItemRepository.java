package edu.university.persistence;
import java.util.List;
import edu.university.domain.MenuItem;
public interface MenuItemRepository {
    List<MenuItem> FindMenu();
}
