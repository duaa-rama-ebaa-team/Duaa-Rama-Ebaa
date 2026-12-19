package edu.university.domain;

/**
 * Represents one item inside an order in the Smart Food Delivery System.
 * <p>
 * An order item links a menu item with the quantity ordered.
 * For example, 2x Burger means the menu item is Burger
 * and the quantity is 2.
 * </p>
 *
 * @author Duaa Omar
 * @version 1.0
 */
public class OrderItem {

    /** The menu item ordered. */
    private MenuItem menuItem;

    /** The quantity ordered of this menu item. */
    private int Quantity;

    /**
     * Creates a new order item.
     *
     * @param menuItem the menu item ordered
     * @param Quantity the quantity ordered
     */
    public OrderItem(MenuItem menuItem, int Quantity) {
        this.menuItem = menuItem;
        this.Quantity = Quantity;
    }

    /**
     * Returns the menu item of this order item.
     *
     * @return the menu item
     */
    public MenuItem getMenuItem() {
        return menuItem;
    }

    /**
     * Returns the quantity ordered.
     *
     * @return the quantity
     */
    public int getQuantity() {
        return Quantity;
    }

    /**
     * Calculates the total price for this order item.
     * <p>
     * Total = quantity * price of the menu item.
     * </p>
     *
     * @return the total price for this item
     */
    public double getTotal() {
        return Quantity * menuItem.getPrice();
    }
}
