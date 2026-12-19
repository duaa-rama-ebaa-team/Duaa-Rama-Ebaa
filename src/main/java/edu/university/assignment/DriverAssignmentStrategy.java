

package edu.university.assignment;

import java.util.List;
import java.util.Optional;
import edu.university.driver.Driver;


public interface DriverAssignmentStrategy {
    Optional<Driver> selectDriver(List<Driver> drivers, AssignmentRequest request);
}
