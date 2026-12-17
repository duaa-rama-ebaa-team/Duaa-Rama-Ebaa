package edu.university.persistence;

import java.util.HashMap;
import java.util.Optional;

import edu.university.domain.User;
import static edu.university.domain.Role.*;

public class InMemoryUserRepository implements UserRepository {
    private HashMap<String, User> users = new HashMap<String, User>();

    @Override
    public Optional<User> findByUsername(String username) {
        return Optional.ofNullable(users.get(username));
    }

    public InMemoryUserRepository() {
        User user1 = new User(129, "yasmen", "01589Eb@u", Customer);
        users.put(user1.getUsername(), user1);

        User manager = new User(130, "manager", "manager123", Manager);
        users.put(manager.getUsername(), manager);
    }
}