package dt23.gabbers.controller;

import dt23.gabbers.model.Driver;
import dt23.gabbers.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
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

    @Transactional
    @PostMapping("/nieuw")
    public ResponseEntity<?> addDriver(@RequestBody Driver driver) {
        driverService.addDriver(driver);
        URI uri = URI.create(String.format("http://localhost:8080/chauffeur/%d", driver.getIdPerson()));
        String responseMessage = "Je hebt een nieuwe driver aangemaakt: " + driver.getSurname();
        return ResponseEntity.created(uri).body(responseMessage);
    }

    @Transactional
    @PutMapping("/bijwerken/{id}")
    public ResponseEntity<?> updateDriver(@PathVariable("id") int id, @RequestBody Driver updatedDriver) {
        try {
            Optional<Driver> existingDriverOptional = driverService.getDriverById(id);
            if (existingDriverOptional.isPresent()) {
                updatedDriver.setIdPerson(id);
                driverService.updateDriver(updatedDriver);
                return ResponseEntity.noContent().build();
            } else {
                updatedDriver.setIdPerson(id);
                driverService.addDriver(updatedDriver);
                URI uri = URI.create(String.format("http://localhost:8080/chauffeur/%d", id));
                return ResponseEntity.created(uri).body(updatedDriver);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public Optional<Driver> getDriverById(@PathVariable int id) {
        return driverService.getDriverById(id);
    }

    @GetMapping("/allemaal")
    public ResponseEntity<List<Driver>> getAllDrivers() {
        try {
            List<Driver> drivers = driverService.getAllDrivers();
            return ResponseEntity.ok(drivers);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}/beschikbaarheid")
    public ResponseEntity<List<Driver>> getAvailabilityByIdPerson(@PathVariable("id") int idPerson) {
        try {
            List<Driver> drivers = driverService.getAvailabilityByIdPerson(idPerson, true);
            return ResponseEntity.ok(drivers);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/beschikbaarheid")
    public ResponseEntity<List<Driver>> getDriversByAvailability(@RequestParam("dag") String day) {
        try {
            String availabilityColumn = mapDayToColumn(day);
            List<Driver> drivers = driverService.getDriversByAvailability(availabilityColumn);
            return ResponseEntity.ok(drivers);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    private String mapDayToColumn(String day) {
        switch (day.toLowerCase()) {
            case "maandag":
                return "availabilityMonday";
            case "dinsdag":
                return "availabilityTuesday";
            case "woensdag":
                return "availabilityWednesday";
            case "donderdag":
                return "availabilityThursday";
            case "vrijdag":
                return "availabilityFriday";
            default:
                throw new IllegalArgumentException("Ongeldige dag: " + day);
        }
    }

    @DeleteMapping("/verwijderen/{id}")
    public ResponseEntity<?> deleteDriver(@PathVariable int id) {
        try {
            driverService.deleteDriver(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (DriverNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}

