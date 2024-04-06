package dt23.gabbers.service;

import dt23.gabbers.model.Driver;
import dt23.gabbers.repository.DriverDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverService {
    private final DriverDAO driverDAO;

    @Autowired
    public DriverService(DriverDAO driverDAO) {
        this.driverDAO = driverDAO;
    }

    // Method to add a new driver
    public void addDriver(int idPerson, boolean license, boolean availabilityMonday, boolean availabilityTuesday,
                          boolean availabilityWednesday, boolean availabilityThursday, boolean availabilityFriday) {
        Driver driver = new Driver(idPerson, license, availabilityMonday, availabilityTuesday,
                availabilityWednesday, availabilityThursday, availabilityFriday);
        driverDAO.addDriver(driver);
    }

    // Method to update an existing driver
    public void updateDriver(int idPerson, boolean license, boolean availabilityMonday, boolean availabilityTuesday,
                             boolean availabilityWednesday, boolean availabilityThursday, boolean availabilityFriday) {
        Driver driver = new Driver(idPerson, license, availabilityMonday, availabilityTuesday,
                availabilityWednesday, availabilityThursday, availabilityFriday);
        driverDAO.updateDriver(driver);
    }

    // Method to remove a driver
    public void deleteDriver(int idPerson) {
        driverDAO.deleteDriver(idPerson);
    }

    // Method to pick up a driver based on ID
    public Driver getDriverById(int idPerson) {
        return driverDAO.getDriverById(idPerson);
    }

    // Method to retrieve all drivers
    public List<Driver> getAllDrivers() {
        return driverDAO.getAllDrivers();
    }
}

