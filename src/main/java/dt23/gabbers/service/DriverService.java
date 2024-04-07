package dt23.gabbers.service;

import dt23.gabbers.model.Driver;
import dt23.gabbers.repository.DriverDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DriverService {
    private final DriverDAO driverDAO;

    @Autowired
    public DriverService(DriverDAO driverDAO) {
        this.driverDAO = driverDAO;
    }

    public void addDriver(Driver driver) { driverDAO.addDriver(driver); }

    public void updateDriver(Driver driver) {
        driverDAO.updateDriver(driver);
    }

    public Optional<Driver> getDriverById(int idDriver) {
        return driverDAO.getDriverById(idDriver);
    }

    public List<Driver> getAllDrivers() {
        return driverDAO.getAllDrivers();
    }

    public List<Driver> getDriverByAvailability(boolean availability) {
        return driverDAO.getDriverByAvailability(availability);
    }

    public void deleteDriver(Driver driver) { driverDAO.deleteDriver(driver.getIdDriver());}
}

