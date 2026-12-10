package edu.university.persistence;
import edu.university.domain.Restaurant;

import java.util.ArrayList;
import java.util.List;


public class InMemoryRestaurantRepository implements RestaurantRepository {
        private List<Restaurant> List1 =new ArrayList<Restaurant >();
    public InMemoryRestaurantRepository(){
        List1.add(new Restaurant("sushi",15,true));
         List1.add(new Restaurant("pizaa",17 ,true));
         List1.add( new Restaurant("pasta",18 , true));

    }
    @Override
    public List<Restaurant> findAll() {
        return List1;
    }
}



