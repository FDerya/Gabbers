package dt23.gabbers.service;

import dt23.gabbers.model.Person;
import dt23.gabbers.DAO.JdbcPersonDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService extends CheckService {
    private final JdbcPersonDAO jdbcpersonDAO;

    @Autowired
    public PersonService(JdbcPersonDAO jdbcpersonDAO) {
        this.jdbcpersonDAO = jdbcpersonDAO;
    }

    public void addPerson(String username, String firstName, String prefix, String surname, String email, String phoneNumber) {
        if (checkPerson(username, firstName, prefix, surname, email, phoneNumber)){
            jdbcpersonDAO.addPerson(username, firstName, prefix, surname, email, phoneNumber);
        }
    }

    public void updatePerson(int id,String username, String firstName, String prefix, String surname, String email, String phoneNumber) {
        if (checkPerson(username, firstName, prefix, surname, email, phoneNumber)){
            jdbcpersonDAO.updatePerson(id, username, firstName, prefix, surname, email, phoneNumber);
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



}