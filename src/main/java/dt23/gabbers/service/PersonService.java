package dt23.gabbers.service;

import dt23.gabbers.model.Person;
import dt23.gabbers.repository.JdbcPersonDAO;
import dt23.gabbers.repository.PersonDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {
    private final PersonDAO personDAO;

    @Autowired
    public PersonService(PersonDAO personDAO) {
        this.personDAO = personDAO;
    }

    public void addPerson(Person person) { personDAO.addPerson(person); }

    public void updatePerson(int id, Person person) {
        personDAO.updatePerson(id, person);
    }

    public Optional<Person> getPersonById(int idPerson) {
        return personDAO.findPersonById(idPerson);
    }

    public List<Person> getAllPersons() {
        return personDAO.findAllPersons();
    }

    public List<Person> getPersonBySurName(String surName) {
        return personDAO.findPersonBySurname(surName);
    }

    public void deletePerson(int idPerson) { personDAO.deletePerson(idPerson);}
}
