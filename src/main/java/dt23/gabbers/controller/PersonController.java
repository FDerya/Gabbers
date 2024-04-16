package dt23.gabbers.controller;


import dt23.gabbers.model.Person;
import dt23.gabbers.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persoon")
public class PersonController {
    private final PersonService personService;

    @Autowired
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @PostMapping("/nieuw")
    public void addPerson(@RequestBody String userName, String password, String firstName, String prefix, String surname, String email, String phoneNumber) {
        personService.addPerson(userName, password, firstName, prefix, surname, email, phoneNumber);
    }

    @PutMapping("/update/{id}")
    public void updatePerson(@PathVariable int id, @RequestBody String userName, String password, String firstName, String prefix, String surname, String email, String phoneNumber) {
        personService.updatePerson(id, userName, password, firstName, prefix, surname, email, phoneNumber);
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
        return personService.getPersonBySurName(surname);
    }
    @GetMapping("/verwijder/{id}")
    public void deletePerson(@PathVariable int id) {
        personService.deletePerson(id);
    }
}
