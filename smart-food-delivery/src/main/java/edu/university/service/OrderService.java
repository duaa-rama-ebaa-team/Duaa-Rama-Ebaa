package edu.university.service;
import edu.university.domain.*;
import edu.university.persistence.OrderRepository;

import java.util.List;

public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public double calculateTotal(List<OrderItem> items) {
        double sum = 0;
        for (int i = 0; i < items.size(); i++) {
            sum += items.get(i).getTotal();
        }
        return sum;
    }

    public Order PlaceOrder(int id, List<OrderItem> items)
    {
        if(items==null|| items.isEmpty()) {
            throw new  IllegalArgumentException ("invalid because the order is empty please fill it ");
        }

for(int i=0;i<=items.size()-1;i++){
    if(items.get(i).getQuantity()<=0){
        throw new  IllegalArgumentException ("the quantity is not real ");}
if(!items.get(i).getMenuItem().getIsAvailable()){
throw new IllegalArgumentException ("this a type is not  avaliable");}}
    Order O1 = new Order(id, Status.Pending, items);
        orderRepository.add(O1);

        return O1;
    }
}