package dt23.gabbers.controller;

import dt23.gabbers.model.Activity;
import dt23.gabbers.model.Participant;
import dt23.gabbers.service.ActivityService;
import dt23.gabbers.service.ParticipantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/deelnemer")
public class ParticipantController {
    private final ParticipantService participantService;
    private ActivityService activityService;

    @Autowired
    public ParticipantController(ParticipantService participantService, ActivityService activityService) {
        this.participantService = participantService;
        this.activityService = activityService;
    }

    @PostMapping("/nieuw")
    ResponseEntity<?> addParticipant(@RequestBody Participant participant) {
        participantService.addParticipant(participant);
        URI uri = URI.create(String.format("http://localhost:8080/deelnemer/%d", participant.getIdPerson()));
        String responseMessage = "Je hebt een nieuwe deelnemer aangemaakt: " + participant.getSurname();
        return ResponseEntity.created(uri).body(responseMessage);
    }

    @PutMapping("/update/{id}")
    ResponseEntity<?> updateParticipant(@PathVariable("id") int id, @RequestBody Participant participant) {
        Optional<Participant> part = getParticipantById(id);
        if (part.isPresent()) {
            participant.setIdPerson(id);
            participantService.updateParticipant(participant);
        }else{
            participantService.addParticipant(participant);
            URI uri = URI.create(String.format("http://localhost:8080/deelnemer/%d",
                    id));
            return ResponseEntity.created(uri)
                    .body(participant);
        }
    return (ResponseEntity<?>) ResponseEntity.notFound();
    }
    @GetMapping("/{id}")
    public Optional<Participant> getParticipantById(@PathVariable int id) {
        return participantService.findParticipantById(id);
    }

    @GetMapping("/{id}/activiteiten")
    public List<Activity> getAllActivities(@PathVariable int id) {
        Optional<Participant> result = getParticipantById(id);
        if (result.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Geen gebruiker gevonden");
        } else {
            return activityService.findActivityPerParticipant(result.get());
        }
    }

    @GetMapping("/all")
    public List<Participant>getAllParticipants() {
        return participantService.findAllParticipants();
    }


    @GetMapping("/achternaam/{surname}")

    public List<Participant> findParticipantsBySurname(@PathVariable String surname) {
        return participantService.findParticipantBySurname(surname);
    }

    @GetMapping("/verwijder/{id}")
    public void deleteParticipant(@PathVariable int id, @RequestBody Participant participant) {
        participant.setIdPerson(id);
        participantService.deleteParticipant(participant);
    }
}
