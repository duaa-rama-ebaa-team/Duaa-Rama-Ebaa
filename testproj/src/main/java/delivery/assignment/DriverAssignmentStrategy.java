

package delivery.assignment;

import java.util.List;
import java.util.Optional;
import delivery.driver.Driver;

/**
 * Strategy contract for selecting an eligible delivery driver.
 */
public interface DriverAssignmentStrategy {
    Optional<Driver> selectDriver(List<Driver> drivers, AssignmentRequest request);
}
