package edu.university.persistence;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

import edu.university.driver.CarDriver;
import edu.university.driver.Driver;
import edu.university.driver.ElectricVehicleDriver;

class DriverFileRepositoryTest {
    @TempDir
    Path tempDir;

    @Test
    void savesAndLoadsDriverRecords() throws IOException {
        Path file = tempDir.resolve("drivers.txt");
        DriverFileRepository repository = new DriverFileRepository(file);

        Driver car = new CarDriver("C|1", "Car Driver", 32.22, 35.25);
        Driver electric = new ElectricVehicleDriver("E1", "EV Driver",
                32.23, 35.26, 75);
        electric.assignToDelivery();

        repository.saveAll(Arrays.asList(car, electric));
        List<Driver> loaded = repository.loadAll();

        assertEquals(2, loaded.size());
        assertEquals("C|1", loaded.get(0).getDriverId());
        assertTrue(loaded.get(0).isAvailable());
        assertFalse(loaded.get(1).isAvailable());
        assertEquals(75, ((ElectricVehicleDriver) loaded.get(1))
                .getBatteryPercentage(), 0.001);
    }

    @Test
    void returnsEmptyListWhenFileDoesNotExist() throws IOException {
        DriverFileRepository repository =
                new DriverFileRepository(tempDir.resolve("missing.txt"));
        assertTrue(repository.loadAll().isEmpty());
    }
}
