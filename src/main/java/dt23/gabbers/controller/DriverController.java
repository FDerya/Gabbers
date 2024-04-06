package dt23.gabbers.controller;

import dt23.gabbers.model.Driver;
import dt23.gabbers.service.DriverService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/driver")
public class DriverController {

    private final DriverService driverService;

    @Autowired
    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    // Endpoint to add a new driver
    @PostMapping("/add")
    public void addDriver(@RequestBody Driver driver) {
        driverService.addDriver(driver.getIdPerson(), driver.isLicense(), driver.isAvailabilityMonday(),
                driver.isAvailabilityTuesday(), driver.isAvailabilityWednesday(),
                driver.isAvailabilityThursday(), driver.isAvailabilityFriday());
    }


    // Endpoint to update an existing driver
    @PutMapping("/update/{idPerson}")
    public void updateDriver(@PathVariable int idPerson, @RequestBody Driver driver) {
        driverService.updateDriver(idPerson, driver.isLicense(), driver.isAvailabilityMonday(),
                driver.isAvailabilityTuesday(), driver.isAvailabilityWednesday(),
                driver.isAvailabilityThursday(), driver.isAvailabilityFriday());
    }

    // Endpoint to remove a driver
    @DeleteMapping("/delete/{idPerson}")
    public void deleteDriver(@PathVariable int idPerson) {
        driverService.deleteDriver(idPerson);
    }

    // Endpoint to retrieve a driver by ID
    @GetMapping("/{idPerson}")
    public Driver getDriverById(@PathVariable int idPerson) {
        return driverService.getDriverById(idPerson);
    }

    // Endpoint to retrieve all drivers
    @GetMapping("/all")
    public List<Driver> getAllDrivers() {
        return driverService.getAllDrivers();
    }
}

