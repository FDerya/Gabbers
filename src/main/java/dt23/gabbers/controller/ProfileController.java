package dt23.gabbers.controller;


import dt23.gabbers.model.Activity;
import dt23.gabbers.model.Driver;
import dt23.gabbers.model.Participant;
import dt23.gabbers.service.ActivityService;
import dt23.gabbers.service.ConversationService;
import dt23.gabbers.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/profiel")
public class ProfileController {
    private PersonService personService;
    private ActivityService activityService;

    @Autowired
    public ProfileController(PersonService personService, ActivityService activityService) {
        this.personService = personService;
        this.activityService = activityService;
    }

/*  Volgens mij kan deze methode eruit: in je eigen profiel kun je geen nieuwe participant aanmaken.
    // Participant
    @PostMapping("/deelnemer/nieuw")
    ResponseEntity<?> addParticipant(@RequestBody Participant participant) {
        personService.addParticipant(participant);
        URI uri = URI.create(String.format("http://localhost:8080/deelnemer/%d", participant.getIdPerson()));
        String responseMessage = "Je hebt een nieuwe deelnemer aangemaakt: " + participant.getSurname();
        return ResponseEntity.created(uri).body(responseMessage);
    }*/

    // Read
    @GetMapping("/deelnemer/{code}")
    @ResponseBody
    Participant getParticipantById(@PathVariable("code") int idParticipant) {
        Optional<Participant> result = personService.findParticipantById(idParticipant);
        if (result.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Deelnemer bestaat niet");
        } else {
            Participant participant = result.get();
            participant.setIdPerson(idParticipant);
            return participant;
        }
    }

    // Update
    // Zelfde geldt voor hier: het is goed om je eigen profiel te kunnen updaten, maar je moet geen nieuwe Participant
    // kunnen maken vanuit je eigen profiel.
//    @PutMapping("/update/{id}")
//    ResponseEntity<?> updateParticipant(@PathVariable("id") int id, @RequestBody Participant participant) {
//        Optional<Participant> part = getParticipantById(id);
//        if (part.isPresent()) {
//            participant.setIdPerson(id);
//            personService.updateParticipant(participant);
//            return ResponseEntity.ok().body(participant);
//
//        } else {
//            personService.addParticipant(participant);
//            URI uri = URI.create(String.format("http://localhost:8080/deelnemer/%d",
//                    id));
//            return ResponseEntity.created(uri)
//                    .body(participant);
//        }
//    }
    // Delete
    @DeleteMapping("/deelnemer/{code}")
    public @ResponseBody void deleteParticipant(@PathVariable int code) {
        Participant participantToDelete = getParticipantById(code);
        personService.deleteParticipant(participantToDelete);
    }

    // List
    @GetMapping("/deelnemer")
    public List<Participant> getAllParticipants() {
        return personService.findAllParticipants();
    }

    @GetMapping("/deelnemer/{id}/activiteiten")
    public List<Activity> getAllActivities(@PathVariable int id) {
        Optional<Participant> result = personService.findParticipantById(id);
        if (result.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Geen gebruiker gevonden");
        } else {
            return activityService.findActivityPerParticipant(result.get());
        }
    }
    @GetMapping("/deelnemer/achternaam/{surname}")
    public List<Participant> getParticipantsBySurname(@PathVariable String surname) {
        return personService.findParticipantBySurname(surname);
    }

    // Driver
    //Create & Update
    @PutMapping("/chauffeur/{id}")
    ResponseEntity<?> updateDriver(@PathVariable("id") int id, @RequestBody Driver driver) {
        Optional<Driver> optionalDriver = personService.getDriverById(id);
        if (optionalDriver.isPresent()) {
            personService.updateDriver(driver);
            return ResponseEntity.ok().body(driver);
        } else {
            personService.addDriver(driver);
            URI uri = URI.create(String.format("http://localhost:8080/profiel/chauffeur/%d", driver.getIdPerson()));
            return ResponseEntity.created(uri).body(driver);
        }
    }

    // Read
    @GetMapping("/chauffeur/{code}")
    @ResponseBody Driver getDriverById(@PathVariable("code") int idDriver) {
        Optional<Driver> result = personService.getDriverById(idDriver);
        if (result.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Chauffeur bestaat niet");
        } else {
            Driver driver = result.get();
            driver.setIdPerson(idDriver);
            return driver;
        }
    }

    // Delete
    @DeleteMapping("/chauffeur/{code}")
    public @ResponseBody void deleteDriver(@PathVariable int code) {
        Driver driverToDelete = getDriverById(code);
        personService.deleteDriver(driverToDelete);
    }

    // List
    @GetMapping("/chauffeur")
    public List<Driver> getAllDrivers() {
        return personService.getAllDrivers();
    }




    // Activity
        // Read

        // Update

        // Delete

        // List

    // Conversation

}
