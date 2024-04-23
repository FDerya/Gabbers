package dt23.gabbers.repository;

import dt23.gabbers.DAO.JdbcDriverDAO;
import dt23.gabbers.DAO.JdbcParticipantDAO;
import dt23.gabbers.DAO.JdbcPersonDAO;
import dt23.gabbers.model.Driver;
import dt23.gabbers.model.Participant;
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

    public void addParticipant(Participant participant){
        int id = jdbcPersonDAO.addPerson(participant);
        participant.setIdPerson(id);
        jdbcParticipantDAO.addParticipant(participant);
    }

    public void addDriver(Driver driver) {
        int id = jdbcPersonDAO.addPerson(driver);
        driver.setIdPerson(id);
        jdbcDriverDAO.addDriver(driver);
    }

    public Optional<Participant> findParticipantById(int participantId){
        return jdbcParticipantDAO.findParticipantById(participantId);
    }
    public void updateParticipant(Participant participant){
        jdbcPersonDAO.updatePerson(participant.getIdPerson(), participant.getUsername(), participant.getHash(), participant.getFirstName(), participant.getPrefix(), participant.getSurname(), participant.getEmail(), participant.getPhoneNumber());
        jdbcParticipantDAO.updateParticipant(participant);
    }
    public List<Participant> findParticipantBySurname(String surname) {
        return jdbcParticipantDAO.findParticipantBySurname(surname);
    }
    public void deleteParticipant(Participant participant){
        jdbcParticipantDAO.deleteParticipant(participant);
        jdbcPersonDAO.deletePerson(participant.getIdPerson());
    }

    public String getSalt(String username){
        return jdbcPersonDAO.getSalt(username);
    }

    public String getHash(String username) {
        return jdbcPersonDAO.getHash(username);
    }

    public boolean findUsername(String username) {
        return jdbcPersonDAO.findUsername(username);
    }

    public boolean findEmail(String email) {
        return jdbcPersonDAO.findEmail(email);
    }
}
