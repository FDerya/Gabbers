package dt23.gabbers.controller;

import dt23.gabbers.model.Driver;
import dt23.gabbers.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/driver")
public class DriverController {

    private final DriverService driverService;

    @Autowired
    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping("/add")
    public void addDriver(@RequestBody Driver driver) {
        driverService.addDriver(driver);
    }

    @PutMapping("/update/{id}")
    public void updateDriver(@PathVariable int id, @RequestBody Driver driver) {
        driverService.updateDriver(driver);
    }

    @GetMapping("/{id}")
    public Optional<Driver> getDriverById(@PathVariable int id) {
        return driverService.getDriverById(id);
    }

    @GetMapping("/all")
    public List<Driver> getAllDrivers() {
        return driverService.getAllDrivers();
    }

    @GetMapping("/availability/{availability}")
    public List<Driver> getDriverByAvailability(@PathVariable boolean availability) {
        return driverService.getDriverByAvailability(availability);
    }
    @GetMapping("/delete/{id}")
    public void deleteDriver(@PathVariable int id, @RequestBody Driver driver) {
        driverService.deleteDriver(driver);
    }
}