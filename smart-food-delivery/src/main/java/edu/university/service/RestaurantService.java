package edu.university.service;

import edu.university.domain.User;
import edu.university.persistence.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import edu.university.domain.Restaurant;
import edu.university.persistence.RestaurantRepository;



public class RestaurantService {
    private final RestaurantRepository findByRestaurant ;

    public RestaurantService( RestaurantRepository  findByRestaurant ) {
        this.findByRestaurant  =findByRestaurant   ;

    }
    public  List<Restaurant> find(boolean isOpen) {
        List<Restaurant> List2 = new ArrayList<Restaurant>();
        List<Restaurant> List1 = findByRestaurant.findAll();
        {
            for (int i = 0; i < List1.size(); i++) {
                if (List1.get(i).getIsOpen() == isOpen) {
                    List2.add(List1.get(i));
                }
            }


            return List2;
        }


    }}










