package edu.university.domain;

/**
 * Represents a user in the Smart Food Delivery System.
 * <p>
 * A user can be a customer, restaurant owner, driver, or admin.
 * Each user has a unique id, username, password, and role
 * that defines what they can do in the system.
 * </p>
 *
 * @author Duaa Omar
 * @version 1.0
 */
public class User {

    /** Unique identifier for the user. */
    private int id;

    /** Username used by the user to log in. */
    private String username;

    /** Password used by the user to log in. */
    private String password;

    /** Role of the user in the system, e.g. CUSTOMER, DRIVER, ADMIN. */
    private Role role;

    /**
     * Creates a new user with the given details.
     *
     * @param id       the unique id of the user
     * @param username the username for login
     * @param password the password for login
     * @param role     the role of the user in the system
     */
    public User(int id, String username, String password, Role role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    /**
     * Returns the unique id of the user.
     *
     * @return the user id
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the username of the user.
     *
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Returns the password of the user.
     *
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Returns the role of the user.
     *
     * @return the role of the user
     */
    public Role getRole() {
        return role;
    }
}
