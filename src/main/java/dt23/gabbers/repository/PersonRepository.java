package dt23.gabbers.repository;

import dt23.gabbers.DAO.JdbcDriverDAO;
import dt23.gabbers.DAO.JdbcParticipantDAO;
import dt23.gabbers.DAO.JdbcPersonDAO;
import dt23.gabbers.model.Driver;
import dt23.gabbers.model.Participant;
import dt23.gabbers.model.Person;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PersonRepository {
    JdbcParticipantDAO jdbcParticipantDAO;
    JdbcPersonDAO jdbcPersonDAO;
    JdbcDriverDAO jdbcDriverDAO;

    public PersonRepository(JdbcParticipantDAO jdbcParticipantDAO, JdbcPersonDAO jdbcPersonDAO, JdbcDriverDAO jdbcDriverDAO) {
        this.jdbcParticipantDAO = jdbcParticipantDAO;
        this.jdbcPersonDAO = jdbcPersonDAO;
        this.jdbcDriverDAO = jdbcDriverDAO;
    }

    public void addParticipant(Participant participant, String salt, String hashedPassword) {
        int id = jdbcPersonDAO.addPerson(participant, salt, hashedPassword);
        participant.setIdPerson(id);
        jdbcParticipantDAO.addParticipant(participant);
    }


    public Optional<Participant> findParticipantById(int participantId) {
        return jdbcParticipantDAO.findParticipantById(participantId);
    }

    public Optional<Person> getPersonById(int idPerson) {
        return jdbcPersonDAO.findPersonById(idPerson);
    }

    public void updatePerson(Person person) {
        jdbcPersonDAO.updatePerson(person);
    }

    public void updateParticipant(Participant participant) {
        jdbcPersonDAO.updatePerson(participant);
        jdbcParticipantDAO.updateParticipant(participant);
    }

    public List<Person> getAllPersons() {
        return jdbcPersonDAO.findAllPersons();
    }

    public List<Participant> findAllParticipants() {
        return jdbcParticipantDAO.findAllParticipants();
    }

    public List<Person> getPersonBySurname(String surname) {
        return jdbcPersonDAO.findPersonBySurname(surname);
    }

    public List<Participant> findParticipantBySurname(String surname) {
        return jdbcParticipantDAO.findParticipantBySurname(surname);
    }

    public void deletePerson(int idPerson) {
        jdbcPersonDAO.deletePerson(idPerson);
    }

    public void deleteParticipant(Participant participant) {
        jdbcParticipantDAO.deleteParticipant(participant);
        jdbcPersonDAO.deletePerson(participant.getIdPerson());
    }


    // Driver
    public void addDriver(Driver driver, String salt, String hashedPassword) {
        int id = jdbcPersonDAO.addPerson(driver, salt, hashedPassword);
        driver.setIdPerson(id);
        jdbcDriverDAO.addDriver(driver);
    }

    public Optional<Driver> getDriverById(int idPerson) {
        return jdbcDriverDAO.getDriverById(idPerson);
    }

    public List<Driver> getAllDrivers() {
        return jdbcDriverDAO.getAllDrivers();
    }

    public void updateDriver(Driver driver) {
        jdbcPersonDAO.updatePerson(driver);
        jdbcDriverDAO.updateDriver(driver);
    }

    public void deleteDriver(Driver driver) {
        jdbcDriverDAO.deleteDriver(driver);
        jdbcPersonDAO.deletePerson(driver.getIdPerson());
    }

    public List<Driver> getDriversByAvailability(String availabilityColumn) {
        return jdbcDriverDAO.getDriversByAvailability(availabilityColumn);
    }

    public List<Driver> getAvailabilityByIdPerson(int idPerson, boolean availability) {
        return jdbcDriverDAO.getAvailabilityByIdPerson(idPerson, availability);
    }


    public String getSalt(String email) {
        return jdbcPersonDAO.getSalt(email);
    }

    public String getHash(String email) {
        return jdbcPersonDAO.getHash(email);
    }

    public boolean findEmail(String email) {
        return jdbcPersonDAO.findEmail(email);
    }

    public int getIdPerson(String email) {
        return jdbcPersonDAO.getIdPerson(email);
    }

    public String getRole(int idPerson) {
        return jdbcParticipantDAO.isIdInDatabase(idPerson) ? "deelnemer" : "chauffeur";
    }
}

