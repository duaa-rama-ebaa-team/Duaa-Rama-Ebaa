package edu.university.service;

import edu.university.persistence.InMemoryUserRepository;
import edu.university.persistence.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {

    private AuthService authService;

    @BeforeEach
    void setUp() {
        UserRepository userRepository = new InMemoryUserRepository();
        authService = new AuthService(userRepository);
    }

    @Test
    void testLoginSuccess() {
        assertTrue(authService.login("yasmen", "01589Eb@u"));
    }

    @Test
    void testLoginWrongPassword() {
        assertFalse(authService.login("yasmen", "wrong123"));
    }

    @Test
    void testLoginUnknownUsername() {
        assertFalse(authService.login("unknown", "123456"));
    }

    @Test
    void testLoginNullUsername() {
        assertFalse(authService.login(null, "01589Eb@u"));
    }

    @Test
    void testLoginNullPassword() {
        assertFalse(authService.login("yasmen", null));
    }
}