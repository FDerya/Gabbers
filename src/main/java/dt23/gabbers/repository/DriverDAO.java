package dt23.gabbers.repository;


import dt23.gabbers.model.Driver;

import java.util.List;


public interface DriverDAO {
    void addDriver(Driver driver);

    void updateDriver(Driver driver);

    void deleteDriver(int idPerson);

    Driver getDriverById(int idPerson);

    List<Driver> getAllDrivers();
}


