package dt23.gabbers.repository;

import dt23.gabbers.DAO.JdbcDriverDAO;
import dt23.gabbers.DAO.JdbcParticipantDAO;
import dt23.gabbers.DAO.JdbcPersonDAO;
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

    public void addParticipant(Participant participant){
        int id = jdbcPersonDAO.addPerson(participant.getUsername(), participant.getFirstName(), participant.getPrefix(), participant.getSurname(), participant.getEmail(), participant.getPhoneNumber());
        participant.setIdPerson(id);
        jdbcParticipantDAO.addParticipant(participant);
    }
    public void addPerson(String username, String firstName, String prefix, String surname, String email, String phoneNumber) {
            jdbcPersonDAO.addPerson(username, firstName, prefix, surname, email, phoneNumber);
    }
    public Optional<Participant> findParticipantById(int participantId){
        return jdbcParticipantDAO.findParticipantById(participantId);
    }
    public Optional<Person> getPersonById(int idPerson) {
        return jdbcPersonDAO.findPersonById(idPerson);
    }

    public void updateParticipant(Participant participant){
        jdbcPersonDAO.updatePerson(participant.getIdPerson(), participant.getUsername(), participant.getFirstName(), participant.getPrefix(), participant.getSurname(), participant.getEmail(), participant.getPhoneNumber());
        jdbcParticipantDAO.updateParticipant(participant);
    }
    public void updatePerson(int id,String username, String firstName, String prefix, String surname, String email, String phoneNumber) {
             jdbcPersonDAO.updatePerson(id, username, firstName, prefix, surname, email, phoneNumber);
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

    public void deleteParticipant(Participant participant){
        jdbcParticipantDAO.deleteParticipant(participant);
        jdbcPersonDAO.deletePerson(participant.getIdPerson());
    }
}
