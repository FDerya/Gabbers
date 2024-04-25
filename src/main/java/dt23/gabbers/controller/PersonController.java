package dt23.gabbers.controller;


import dt23.gabbers.model.Participant;
import dt23.gabbers.model.Person;
import dt23.gabbers.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persoon")
public class PersonController {
    private PersonService personService;

    @Autowired
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    // Methode is nog niet af. Wat als de optional empty is? Gaan we met ResponseEntity werken?
    // Waarom gebruiken we eigenlijk updatePerson?
    @PutMapping("/update/{id}")
    public void updatePerson(@PathVariable("id") int id, @RequestBody Person person) {
        Optional<Participant> optionalParticipant = personService.findParticipantById(id);
        if (optionalParticipant.isPresent()) {
            personService.updatePerson(person);
        }
    }

    @GetMapping("/{id}")
    public Optional<Person> getPersonById(@PathVariable int id) {
        return personService.getPersonById(id);
    }

    @GetMapping("/all")
    public List<Person> getAllPersons() {
        return personService.getAllPersons();
    }

    @GetMapping("/achternaam/{surname}")
    public List<Person> getPersonBySurName(@PathVariable String surname) {
        return personService.getPersonBySurname(surname);
    }
    @GetMapping("/verwijder/{id}")
    public void deletePerson(@PathVariable int id) {
        personService.deletePerson(id);
    }
}
