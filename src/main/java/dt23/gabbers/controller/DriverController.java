package dt23.gabbers.controller;

import dt23.gabbers.model.Bus;
import dt23.gabbers.model.Driver;
import dt23.gabbers.service.BusService;
import dt23.gabbers.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/chauffeur")
public class DriverController {

    private final DriverService driverService;
    private BusService busService;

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
    @GetMapping("/{idChauffeur}/bus")
    public List<Bus> getBusesForDriver(@PathVariable int idChauffeur) {
        Optional<Driver> driver = driverService.getDriverById(idChauffeur);
        if (driver.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Chauffeur niet gevonden");
        } else {
            return busService.findBusPerDriver(driver.get());
        }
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