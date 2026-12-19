package edu.university.persistence;

import edu.university.driver.BicycleDriver;
import edu.university.driver.Driver;
import edu.university.driver.MotorcycleDriver;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DriverFileRepositoryExtrasTest {

    @TempDir
    Path tempDir;

    @Test
    void savesAndLoadsBicycleAndMotorcycleDrivers() throws IOException {
        DriverFileRepository repository = new DriverFileRepository(tempDir.resolve("nested").resolve("drivers.txt"));

        repository.saveAll(Arrays.asList(
                new BicycleDriver("B1", "Bike", 32.1, 35.1),
                null,
                new MotorcycleDriver("M1", "Moto", 32.2, 35.2)));
        List<Driver> loaded = repository.loadAll();

        assertEquals(2, loaded.size());
        assertTrue(loaded.get(0) instanceof BicycleDriver);
        assertTrue(loaded.get(1) instanceof MotorcycleDriver);
    }

    @Test
    void rejectsNullArguments() {
        assertThrows(IllegalArgumentException.class, () -> new DriverFileRepository(null));
        DriverFileRepository repository = new DriverFileRepository(tempDir.resolve("d.txt"));
        assertThrows(IllegalArgumentException.class, () -> repository.saveAll(null));
    }

    @Test
    void loadingSkipsBlankLinesButRejectsBrokenRecords() throws IOException {
        Path file = tempDir.resolve("broken.txt");
        DriverFileRepository repository = new DriverFileRepository(file);

        Files.write(file, Arrays.asList("", "   "), StandardCharsets.UTF_8);
        assertTrue(repository.loadAll().isEmpty());

        Files.write(file, Arrays.asList("garbage"), StandardCharsets.UTF_8);
        assertThrows(IOException.class, repository::loadAll);

        Files.write(file, Arrays.asList("TRUCK|YQ==|YQ==|1|1|true|-1"), StandardCharsets.UTF_8);
        assertThrows(IOException.class, repository::loadAll);
    }
}
