package edu.university.persistence;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import edu.university.driver.BicycleDriver;
import edu.university.driver.CarDriver;
import edu.university.driver.Driver;
import edu.university.driver.ElectricVehicleDriver;
import edu.university.driver.MotorcycleDriver;


public class DriverFileRepository {
    private static final int FIELD_COUNT = 7;

    private final Path filePath;

    public DriverFileRepository(Path filePath) {
        if (filePath == null) {
            throw new IllegalArgumentException("File path is required.");
        }
        this.filePath = filePath;
    }

    public void saveAll(List<Driver> drivers) throws IOException {
        if (drivers == null) {
            throw new IllegalArgumentException("Driver list cannot be null.");
        }
        Path parent = filePath.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        try (BufferedWriter writer = Files.newBufferedWriter(
                filePath, StandardCharsets.UTF_8)) {
            for (Driver driver : drivers) {
                if (driver == null) {
                    continue;
                }
                String type = driverType(driver);
                double battery = driver instanceof ElectricVehicleDriver
                        ? ((ElectricVehicleDriver) driver).getBatteryPercentage() : -1.0;
                String line = type + "|"
                        + encode(driver.getDriverId()) + "|"
                        + encode(driver.getName()) + "|"
                        + driver.getCurrentLatitude() + "|"
                        + driver.getCurrentLongitude() + "|"
                        + driver.isAvailable() + "|"
                        + battery;
                writer.write(line);
                writer.newLine();
            }
        }
    }

    public List<Driver> loadAll() throws IOException {
        List<Driver> drivers = new ArrayList<Driver>();
        if (!Files.exists(filePath)) {
            return drivers;
        }

        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    drivers.add(parseDriver(line));
                } catch (RuntimeException exception) {
                    throw new IOException("Invalid driver record at line " + lineNumber, exception);
                }
            }
        }
        return drivers;
    }

    private Driver parseDriver(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length != FIELD_COUNT) {
            throw new IllegalArgumentException("Expected " + FIELD_COUNT + " fields.");
        }
        String id = decode(parts[1]);
        String name = decode(parts[2]);
        double latitude = Double.parseDouble(parts[3]);
        double longitude = Double.parseDouble(parts[4]);
        boolean available = Boolean.parseBoolean(parts[5]);
        double battery = Double.parseDouble(parts[6]);

        Driver driver = createDriver(parts[0], id, name, latitude, longitude, battery);
        if (!available) {
            driver.assignToDelivery();
        }
        return driver;
    }

    private Driver createDriver(String type, String id, String name,
                                double latitude, double longitude, double battery) {
        switch (type) {
            case "BICYCLE":
                return new BicycleDriver(id, name, latitude, longitude);
            case "MOTORCYCLE":
                return new MotorcycleDriver(id, name, latitude, longitude);
            case "CAR":
                return new CarDriver(id, name, latitude, longitude);
            case "ELECTRIC":
                return new ElectricVehicleDriver(id, name, latitude, longitude, battery);
            default:
                throw new IllegalArgumentException("Unknown driver type.");
        }
    }

    private String driverType(Driver driver) {
        if (driver instanceof ElectricVehicleDriver) return "ELECTRIC";
        if (driver instanceof MotorcycleDriver) return "MOTORCYCLE";
        if (driver instanceof CarDriver) return "CAR";
        if (driver instanceof BicycleDriver) return "BICYCLE";
        throw new IllegalArgumentException("Unsupported driver type: " + driver.getClass());
    }

    private String encode(String value) {
        return Base64.getEncoder().encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private String decode(String value) {
        return new String(Base64.getDecoder().decode(value), StandardCharsets.UTF_8);
    }
}
