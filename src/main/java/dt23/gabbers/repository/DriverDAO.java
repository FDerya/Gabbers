package dt23.gabbers.repository;

import dt23.gabbers.model.Driver;

import java.util.List;
import java.util.Optional;

public interface DriverDAO {
    void addDriver(Driver driver);
    Optional<Driver> getDriverById(int idDriver);
    List<Driver> getAllDrivers();
    void updateDriver(Driver driver);
    List<Driver> getDriverByAvailability(boolean availability);
    void deleteDriver(int idDriver);
}

