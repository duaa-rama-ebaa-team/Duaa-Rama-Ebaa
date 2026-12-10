package edu.university.persistence;
import edu.university.domain.*;
import java.util.ArrayList;
import java.util.List;

public class InMemoryOrderRepository implements OrderRepository {


    private List<Order> orders = new ArrayList<Order>();

    public InMemoryOrderRepository() {


    }

    @Override
    public void add(Order order) {
        orders.add( order );
    }
}






