

package delivery.assignment;

import java.util.List;
import java.util.Optional;
import delivery.driver.Driver;


public interface DriverAssignmentStrategy {
    Optional<Driver> selectDriver(List<Driver> drivers, AssignmentRequest request);
}
