package dt23.gabbers.repository;

import dt23.gabbers.model.Driver;

import java.util.List;
import java.util.Optional;

public interface DriverDAO {
    void addDriver(Driver driver);
    Optional<Driver> getDriverById(int idPerson);
    List<Driver> getAllDrivers();
    void updateDriver(Driver driver);
    List<Driver> getDriversByAvailability(String availabilityColumn);
    List<Driver> getAvailabilityByIdPerson(int idPerson, boolean availability);
    void deleteDriver(int idPerson);
}

