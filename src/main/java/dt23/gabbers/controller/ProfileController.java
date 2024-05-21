package dt23.gabbers.controller;

import dt23.gabbers.service.ActivityService;
import dt23.gabbers.service.ConversationService;
import dt23.gabbers.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    @PostMapping("/nieuw")
    ResponseEntity<?> addParticipant(@RequestBody Participant participant) {
        personService.addParticipant(participant);
        URI uri = URI.create(String.format("http://localhost:8080/deelnemer/%d", participant.getIdPerson()));
        String responseMessage = "Je hebt een nieuwe deelnemer aangemaakt: " + participant.getSurname();
        return ResponseEntity.created(uri).body(responseMessage);
    }*/

    // Read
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

    // Driver
        // Read

        // Update

        // Delete

        // List

    // Activity
        // Read

        // Update

        // Delete

        // List

    // Conversation

}
