package dt23.gabbers.controller;

import dt23.gabbers.model.Driver;
import dt23.gabbers.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/chauffeur")
public class DriverController {

    private final DriverService driverService;

    @Autowired
    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping("/toevoegen")
    public void addDriver(@RequestBody Driver driver) {
        driverService.addDriver(driver);
    }

    @PutMapping("/bijwerken/{idChauffeur}")
    public void updateDriver(@PathVariable int idChauffeur, @RequestBody Driver driver) {
        driverService.updateDriver(driver);
    }

    @GetMapping("/{idChauffeur}")
    public Optional<Driver> getDriverById(@PathVariable int idChauffeur) {
        return driverService.getDriverById(idChauffeur);
    }

    @GetMapping("/allemaal")
    public List<Driver> getAllDrivers() {
        return driverService.getAllDrivers();
    }

    @GetMapping("/beschikbaarheid/{beschikbaarheid}")
    public List<Driver> getDriverByAvailability(@PathVariable boolean beschikbaarheid) {
        return driverService.getDriverByAvailability(beschikbaarheid);
    }
    @DeleteMapping("/verwijderen/{idChauffeur}")
    public void deleteDriver(@PathVariable int idChauffeur) {
        driverService.deleteDriver(idChauffeur);
    }
}