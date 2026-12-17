package edu.university.domain;

public class Restaurant
{
    private String name;
    private int id;
    private boolean isOpen;
    private double deliveryZoneKm = 10.0;
    private double minOrderValue = 0.0;

    public Restaurant(String name, int id, boolean isOpen) {
        this.name = name;
        this.id = id;
        this.isOpen = isOpen;
    }

    public Restaurant(String name, int id, boolean isOpen,
                      double deliveryZoneKm, double minOrderValue) {
        this(name, id, isOpen);
        this.deliveryZoneKm = deliveryZoneKm;
        this.minOrderValue = minOrderValue;
    }

    public Restaurant() {
    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", isOpen=" + isOpen +
                '}';
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean getIsOpen() {
        return isOpen;
    }

    public double getDeliveryZoneKm() {
        return deliveryZoneKm;
    }

    public double getMinOrderValue() {
        return minOrderValue;
    }
}