package dt23.gabbers.controller;

import dt23.gabbers.model.Driver;
import dt23.gabbers.service.DriverService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import dt23.gabbers.model.Admin;
import dt23.gabbers.service.AdminService;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private AdminService adminService;
    private final DriverService driverService;
    private final HttpServletRequest request;

    @Autowired
    public AdminController(AdminService adminService, DriverService driverService, HttpServletRequest request) {
        this.adminService = adminService;
        this.driverService = driverService;
        this.request = request;
    }

    @PutMapping("/update/{id}")
    ResponseEntity<?> putAdmin( @RequestBody Admin admin, @PathVariable("id") int id) {
        Optional<Admin> part = getAdminById(id);
        if (part.isPresent()) {
            admin.setIdAdmin(id);
            adminService.updateAdmin(admin);
            return ResponseEntity.ok().body(admin);
        }else{
            adminService.addAdmin(admin);
            URI uri = URI.create(String.format("http://localhost:8080/deelnemer/%d",
                    id));
            return ResponseEntity.created(uri)
                    .body(admin);
        }
    }
    @GetMapping("/{id}")
    public Optional<Admin> getAdminById(@PathVariable int id) {
        return adminService.findAdminById(id);
    }
    @GetMapping("/all")
    public List<Admin> getAllAdmins() {
        return adminService.findAllAdmins();
    }
    @GetMapping("/username")
    public Optional<Admin> findAdminsByUsername(@RequestParam String username) {
        return adminService.findAdminByUsername(username);
    }
    @GetMapping("/verwijder/{id}")
    public void deleteAdmin(@PathVariable int id, @RequestBody Admin admin) {
        admin.setIdAdmin(id);
        adminService.deleteAdmin(admin);
    }

    @Transactional
    @PostMapping("/chauffeur/nieuw")
    public ResponseEntity<?> addOrUpdateDriver(@RequestBody Driver driver) {
        try {
            if (driver.getIdPerson() == 0) {
                driverService.addDriver(driver);
            } else {
                driverService.updateDriver(driver);
            }

            String requestURI = request.getRequestURI();
            URI baseUri = URI.create(request.getScheme() + "://" + request.getServerName() + ":" +
                    request.getServerPort() + requestURI);
            URI driverUri = baseUri.resolve(driver.getIdPerson() + "");

            String responseMessage = (driver.getIdPerson() == 0) ?
                    "Je hebt een nieuwe driver aangemaakt: " + driver.getSurname() :
                    "Je hebt de driver bijgewerkt met ID: " + driver.getIdPerson();

            return ResponseEntity.created(driverUri).body(responseMessage);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/chauffeur/{id}")
    public Optional<Driver> getDriverById(@PathVariable int id) {
        return driverService.getDriverById(id);
    }

    @GetMapping("/chauffeur/allemaal")
    public ResponseEntity<List<Driver>> getAllDrivers() {
        try {
            List<Driver> drivers = driverService.getAllDrivers();
            return ResponseEntity.ok(drivers);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/chauffeur/{id}/beschikbaarheid")
    public ResponseEntity<List<Driver>> getAvailabilityByIdPerson(@PathVariable("id") int idPerson) {
        try {
            List<Driver> drivers = driverService.getAvailabilityByIdPerson(idPerson, true);
            return ResponseEntity.ok(drivers);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/chauffeur/beschikbaarheid")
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

    @DeleteMapping("/chauffeurverwijderen/{id}")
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

