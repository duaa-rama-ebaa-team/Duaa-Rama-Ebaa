package edu.university.persistence;
import edu.university.domain.User ;
import java.util.Optional;
public interface UserRepository
{
      Optional<User> findByUsername(String username);


}
