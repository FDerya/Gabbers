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

    public void addPerson(String userName, String password, String firstName, String prefix, String surname, String email, String phoneNumber) {
        if (checkUsername(userName)&&checkFirstName(firstName)&&checkPrefix(prefix)&&checkSurname(surname)&&checkEmail(email)&&checkPhoneNumber(phoneNumber)){
            jdbcpersonDAO.addPerson(userName, password, firstName, prefix, surname, email, phoneNumber);
        }
    }

    public void updatePerson(int id,String userName, String password, String firstName, String prefix, String surname, String email, String phoneNumber) {
        if (checkUsername(userName)&&checkFirstName(firstName)&&checkPrefix(prefix)&&checkSurname(surname)&&checkEmail(email)&&checkPhoneNumber(phoneNumber)){
            jdbcpersonDAO.updatePerson(id, userName, password, firstName, prefix, surname, email, phoneNumber);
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


    private boolean checkUsername(String username) {
        return (username.matches("[a-zA-Z]{15}"));
    }



    private boolean checkFirstName(String firstName) {
        if (firstName.matches("[a-zA-Z]*")) {
            return (firstName.length() <= 45);
      }
        return false;
    }

    private boolean checkPrefix(String prefix) {
        if (prefix.matches("[a-zA-Z]*")) {
            return (prefix.length() <= 10);
        }
        return false;
    }


    private boolean checkSurname(String surname) {
        if (surname.matches("[a-zA-Z]*")) {
            return (surname.length() <= 45);
       }
        return false;
    }
    private boolean checkEmail(String email){
        return (email.matches("^(?=.{1,64}@)[A-Za-z0-9_-]+(\\\\.[A-Za-z0-9_-]+)*@[^-][A-Za-z0-9-]+(\\\\.[A-Za-z0-9-]+)*(\\\\.[A-Za-z]{2,})$"));
    }
    private boolean checkPhoneNumber(String phoneNumber){
        return (phoneNumber.matches("[0]\\d{9}"+"|^(\\\\+\\\\d{1,3}\\d{9})"));
    }
}