package edu.university.domain;

public class OrderItem {
private MenuItem menuItem;
private int Quantity;

    public OrderItem (MenuItem menuItem,int Quantity){
     this.menuItem=menuItem;
     this.Quantity=Quantity;

    }
    public MenuItem getMenuItem(){
        return menuItem;

    }
    public int getQuantity(){
        return  Quantity;

    }
public double getTotal(){
    return   Quantity* menuItem.getPrice();


}

}
