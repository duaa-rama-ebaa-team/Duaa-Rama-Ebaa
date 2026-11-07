package edu.university.domain;

public class MenuItem
{
    private String name;
    private String type;
    private double price;
    private  Restaurant Resu;
    private boolean isAvailable;
private int id;

    @Override
    public String toString() {
        return "MenuItem{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", price=" + price +
                ", Resu=" + Resu +
                ", isAvailable=" + isAvailable +
                ", id=" + id +
                '}';
    }

    public MenuItem (int id, String name, String type, double price, Restaurant Resu, boolean isAvailable) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
        this.Resu = Resu;
        this. isAvailable =  isAvailable;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getType() {
        return type;

    }
    public double getPrice() {
        return price ;

    }
    public Restaurant  getResu() {
        return Resu;

    }
    public boolean  getIsAvailable() {
        return isAvailable;

    }








}
