package edu.university.presentation;

import edu.university.persistence.InMemoryUserRepository;
import edu.university.service.AuthService;
import edu.university.persistence.InMemoryRestaurantRepository;
import edu.university.service.RestaurantService;
import edu.university.persistence.InMemoryMenuItemRepository;
import edu.university.service.MenuItemService;
import edu.university.persistence.InMemoryOrderRepository;
import edu.university.service.OrderService;
import edu.university.domain.OrderItem;
import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args){

        InMemoryUserRepository o1=new InMemoryUserRepository();
        AuthService o2=new AuthService(o1);
System.out.println(o2.login("yasmen","01589Eb@u"));
        InMemoryRestaurantRepository O3=new InMemoryRestaurantRepository();
        RestaurantService o4=new RestaurantService(O3);
        System.out.println(o4.find(true));
        System.out.println(o4.find(false));
        InMemoryMenuItemRepository o5=new InMemoryMenuItemRepository();
        MenuItemService o6=new MenuItemService(o5);
        System.out.println(o6.fMenu(true,100));
        System.out.println(o6.fMenu(false,100));
        List <OrderItem> oi=new  ArrayList <OrderItem>();
        InMemoryOrderRepository o7=new InMemoryOrderRepository();
        OrderService o8 = new OrderService(o7);
        oi.add (new OrderItem(o5.FindMenu().get(0), 2));
        System.out.println(o8.calculateTotal(oi));





    }
}
