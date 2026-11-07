package edu.university.domain;

import java.util.LinkedList;
import java.util.List;
public class Order {

    private int idOrder;
    private Status status;
    private List<OrderItem> items;

public  Order( int idOrder,   Status status,List<OrderItem> items) {
    this.idOrder=idOrder;
    this. items =   new LinkedList<>(items);
    this.status=status;
}
    public int getIdOrder(){
        return idOrder;
    }
    public Status getStu(){
        return status;
    }
        public List<OrderItem> getOrdercust(){
            return items ;

        }





}
