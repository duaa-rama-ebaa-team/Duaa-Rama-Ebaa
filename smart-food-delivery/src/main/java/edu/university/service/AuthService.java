package edu.university.service;
import edu.university.domain.User;
import edu.university.persistence.UserRepository;

import java.net.PasswordAuthentication;
import java.util.Optional;


public  class AuthService  {
    private final UserRepository findByUsername ;

    public AuthService(UserRepository findByUsername  ) {
        this.findByUsername =findByUsername  ;

    }
   public boolean login( String username,String password) {

       if (username == null || password == null) {
           return false;
       }

       Optional<User> optionalUser = findByUsername.findByUsername(username);
       if (!optionalUser.isPresent()) {
           return false;
       }

     return optionalUser.get().getPassword().equals(password);
   }
}
