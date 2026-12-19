
package edu.university.service;

import edu.university.domain.User;
import edu.university.persistence.UserRepository;

import java.util.Optional;

public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean login(String username, String password) {
        return getErrorMessage(username, password).isEmpty();
    }

    public Optional<String> getErrorMessage(String username, String password) {

        if (username == null || password == null) {
            return Optional.of("Invalid username or password");
        }

        Optional<User> user = userRepository.findByUsername(username);

        if (!user.isPresent()) {
            return Optional.of("Invalid username or password");
        }

        if (!user.get().getPassword().equals(password)) {
            return Optional.of("Invalid username or password");
        }

        return Optional.empty();
    }
}
