package dt23.gabbers.service;


import dt23.gabbers.model.Bus;
import dt23.gabbers.model.Driver;
import dt23.gabbers.repository.BusRepository;
import dt23.gabbers.repository.DriverDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DriverService {
    private final DriverDAO driverDAO;
    private BusRepository busRepository;


    @Autowired
    public DriverService(DriverDAO driverDAO) {
        this.driverDAO = driverDAO;
        this.busRepository = busRepository;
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

    public List<Driver> findDriverPerBus(Bus bus) {
       return busRepository.getDriverPerBus(bus);
   }
    public void deleteDriver(int idDriver) { driverDAO.deleteDriver(idDriver); }

}


