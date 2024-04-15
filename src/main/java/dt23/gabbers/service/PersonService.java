package dt23.gabbers.service;

import dt23.gabbers.model.Person;
import dt23.gabbers.repository.JdbcPersonDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {
    private final JdbcPersonDAO jdbcpersonDAO;

    @Autowired
    public PersonService(JdbcPersonDAO jdbcpersonDAO) {
        this.jdbcpersonDAO = jdbcpersonDAO;
    }

    public void addPerson(Person person) {
        if (checkPerson(person)) {
            jdbcpersonDAO.addPerson(person);
        }
    }

    public void updatePerson(int id, Person person) {
        if (checkPerson(person)) {
            jdbcpersonDAO.updatePerson(id, person);
        }
    }

    public Optional<Person> getPersonById(int idPerson) {
        return jdbcpersonDAO.findPersonById(idPerson);
    }

    public List<Person> getAllPersons() {
        return jdbcpersonDAO.findAllPersons();
    }

    public List<Person> getPersonBySurName(String surName) {
        return jdbcpersonDAO.findPersonBySurname(surName);
    }

    public void deletePerson(int idPerson) {
        jdbcpersonDAO.deletePerson(idPerson);
    }

    private boolean checkPerson(Person person) {
        return (checkUsername(person) && (checkFirstName(person) && (checkPrefix(person) && (checkSurname(person) && (checkEmail(person) && (checkPhoneNumber(person)))))));
    }

    private boolean checkUsername(Person person) {
        return (person.getUsername().matches("[a-zA-Z]{15}"));
    }

    private boolean checkFirstName(Person person) {
        if (person.getFirstName().matches("[a-zA-Z]*")) {
            return (person.getUsername().length() < 45);
        }
        return false;
    }

    private boolean checkPrefix(Person person) {
        if (person.getPrefix().matches("[a-zA-Z]*")) {
            return (person.getPrefix().length() < 10);
        }
        return false;
    }

    private boolean checkSurname(Person person) {
        if (person.getSurname().matches("[a-zA-Z]*")) {
            return (person.getPrefix().length() < 45);
        }
        return false;
    }
    private boolean checkEmail(Person person){
        return (person.getEmail().matches("^(?=.{1,64}@)[A-Za-z0-9_-]+(\\\\.[A-Za-z0-9_-]+)*@[^-][A-Za-z0-9-]+(\\\\.[A-Za-z0-9-]+)*(\\\\.[A-Za-z]{2,})$"));
    }
    private boolean checkPhoneNumber(Person person){
        return (person.getPhoneNumber().matches("[0]\\d{9}"+"|^(\\\\+\\\\d{1,3}\\d{9})"));
    }
}