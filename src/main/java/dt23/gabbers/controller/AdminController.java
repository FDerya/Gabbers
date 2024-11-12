package dt23.gabbers.controller;

import dt23.gabbers.model.Admin;
import dt23.gabbers.model.Bus;
import dt23.gabbers.model.Driver;
import dt23.gabbers.model.Participant;
import dt23.gabbers.service.*;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/admin")
public class AdminController {
    private static final Logger logger = LoggerFactory.getLogger(AdminController.class);
    private AdminService adminService;
    private PersonService personService;
    private BusService busService;
    private ConversationService conversationService;
    private HttpServletRequest request;

    @Autowired
    public AdminController(AdminService adminService, PersonService personService,BusService busService, HttpServletRequest request,
                           ConversationService conversationService) {
        this.adminService = adminService;
        this.personService = personService;
        this.busService = busService;
        this.conversationService = conversationService;
        this.request = request;

    }

    @PutMapping("/update/{id}")
    ResponseEntity<?> putAdmin(@RequestBody Admin admin, @PathVariable("id") int id) {
        Optional<Admin> part = getAdminById(id);
        if (part.isPresent()) {
            admin.setIdAdmin(id);
            adminService.updateAdmin(admin);
            return ResponseEntity.ok().body(admin);
        } else {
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
    public Optional<Admin> findAdminByEmail(@RequestParam String email) {
        return adminService.findAdminByEmail(email);
    }

    @GetMapping("/verwijder/{id}")
    public void deleteAdmin(@PathVariable int id, @RequestBody Admin admin) {
        admin.setIdAdmin(id);
        adminService.deleteAdmin(admin);
    }


    // Driver
    @PostMapping({"/chauffeur/nieuw", "/chauffeur/bijwerken/{id}"})
    public ResponseEntity<?> addOrUpdateDriver(@RequestBody Driver driver, HttpServletRequest request) {
        try {
            if (driver.getIdPerson() == 0) {
                personService.addDriver(driver);
                String responseMessage = "Je hebt een nieuwe driver aangemaakt: " + driver.getSurname();
                URI driverUri = getDriverOrParticipantUri(request, driver.getIdPerson());
                return ResponseEntity.created(driverUri).body(responseMessage);
            } else {
                personService.updateDriver(driver);
                String responseMessage = "Je hebt de driver bijgewerkt met ID: " + driver.getIdPerson();
                URI driverUri = getDriverOrParticipantUri(request, driver.getIdPerson());
                return ResponseEntity.ok().body(responseMessage);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/chauffeur/{id}")
    public Optional<Driver> getDriverById(@PathVariable int id) {
        return personService.getDriverById(id);
    }

    @GetMapping("/chauffeur/allemaal")
    public ResponseEntity<List<Driver>> getAllDrivers() {
        try {
            List<Driver> drivers = personService.getAllDrivers();
            return ResponseEntity.ok(drivers);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/chauffeur/verwijderen/{id}")
    public ResponseEntity<?> deleteDriver(@PathVariable int id) {
        try {
            Optional<Driver> driver = personService.getDriverById(id);
            logger.error("Driver is opgehaald");
            if (driver.isPresent()) {
                personService.deleteDriver(driver.get());
                logger.error("Driver is verwijderd");
                return ResponseEntity.noContent().build();
            } else {
                logger.error("Driver is niet gevonden");
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/chauffeur/{id}/beschikbaarheid")
    public ResponseEntity<List<Driver>> getAvailabilityByIdPerson(@PathVariable("id") int idPerson) {
        try {
            List<Driver> drivers = personService.getAvailabilityByIdPerson(idPerson, true);
            return ResponseEntity.ok(drivers);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/chauffeur/beschikbaarheid/{dag}")
    public ResponseEntity<List<Driver>> getDriversByAvailability(@PathVariable("dag") String day) {
        try {
            String availabilityColumn = mapDayToColumn(day);
            List<Driver> drivers = personService.getDriversByAvailability(availabilityColumn);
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

    // Voor de Uri's. Misschien hiervoor ook een aparte klasse maken??
    private URI getBaseUri(HttpServletRequest request) {
        String requestUri = request.getRequestURI();
        String baseUriString = request.getScheme() + "://" + request.getServerName() + ":" +
                request.getServerPort() + requestUri;
        return URI.create(baseUriString);
    }

    private URI getDriverOrParticipantUri(HttpServletRequest request, int idPerson) {
        URI baseUri = getBaseUri(request);
        return baseUri.resolve(String.valueOf(idPerson));
    }

    // Participants
    @GetMapping("/deelnemer/all")
    public List<Participant> getAllParticipants() {
        return personService.findAllParticipants();
    }

    @GetMapping("/deelnemer/achternaam/{surname}")
    public List<Participant> getParticipantsBySurname(@PathVariable String surname) {
        return personService.findParticipantBySurname(surname);
    }

    @GetMapping("/deelnemer/verwijderen/{id}")
    public ResponseEntity<?> deleteParticipant(@PathVariable int id) {
        try {
            Optional<Participant> participant = personService.findParticipantById(id);
            logger.error("Deelnemer wordt opgehaald");
            if (participant.isPresent()) {
                personService.deleteParticipant(participant.get());
                logger.error("Deelnemer is verwijderd");
                return ResponseEntity.noContent().build();
            } else {
                logger.error("Deelnemer is niet gevonden");
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

    }

    // Bus
    @PutMapping("/bus/createUpdate/{numberPlateBus}")
    ResponseEntity<?> updateCreateBus(@RequestBody Bus bus, @PathVariable("numberPlateBus") String numberPlateBus) {
        Optional<Bus> optionalBus = busService.findBusById(numberPlateBus);
        if (optionalBus.isPresent()) {
            busService.updateBus(bus);
            String msg = "De bus is bijgewerkt, nummerplaat: " + numberPlateBus;
            return ResponseEntity.ok().body(msg);
        } else {
            busService.saveBus(bus);
            URI uri = URI.create(String.format("http://localhost:8080/bus/%s", bus.getNumberPlateBus()));
            return ResponseEntity.created(uri).body(bus);
        }
    }

    @GetMapping("/bus/{numberPlateBus}")
    public Bus getBusByNumberPlate(@PathVariable String numberPlateBus) {
        return busService.findBusById(numberPlateBus).orElse(null);
    }

    @GetMapping("/bus/all")
    public List<Bus> getAllBuses() {
        return busService.findAllBuses();
    }

    @DeleteMapping("/bus/delete/{numberPlateBus}")
    public ResponseEntity<?> deleteBus(@PathVariable String numberPlateBus) {
        Optional<Bus> bus = busService.findBusById(numberPlateBus);
        if (bus.isPresent()) {
            busService.deleteBus(numberPlateBus);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }

}
}