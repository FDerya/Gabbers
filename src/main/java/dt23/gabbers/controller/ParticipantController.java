package dt23.gabbers.controller;

import dt23.gabbers.model.Participant;
import dt23.gabbers.service.ParticipantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/deelnemer")
public class ParticipantController {
    private final ParticipantService participantService;

    @Autowired
    public ParticipantController(ParticipantService participantService) {
        this.participantService = participantService;
    }

    @PostMapping("/toevoegen")
    public void addParticipant(@RequestBody Participant participant) {
        participantService.addParticipant(participant);
    }

    @PutMapping("/update/{id}")
    public void updateParticipant(@PathVariable int id, @RequestBody Participant participant) {
        participantService.updateParticipant(participant);
    }

    @GetMapping("/{id}")
    public Optional<Participant> getParticipantById(@PathVariable int id) {
        return participantService.findParticipantById(id);
    }

    @GetMapping("/all")
    public List<Participant> getAllParticipants() {
        return participantService.findAllParticipants();
    }

    @GetMapping("/achternaam")
    public List<Participant> findParticipantsBySurname(@PathVariable String surName) {
        return participantService.findParticipantBySurname(surName);
    }

    @GetMapping("/verwijder/{id}")
    public void deleteParticipant(@PathVariable int id, @RequestBody Participant participant) {
        participantService.deleteParticipant(participant);
    }
}
