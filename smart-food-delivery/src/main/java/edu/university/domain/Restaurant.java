package edu.university.domain;

public class Restaurant
{
    private String name;
    private int id;
    private boolean isOpen;
   public Restaurant(String name,int id,boolean isOpen){
        this.name=name;
        this.id=id;
        this.isOpen=isOpen;
    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", isOpen=" + isOpen +
                '}';
    }

    public Restaurant(){

    }
    public int getId() {
        return id;
    }
    public String getName () {
        return name;
    }
    public  boolean getIsOpen () {
        return isOpen;
    }


}
