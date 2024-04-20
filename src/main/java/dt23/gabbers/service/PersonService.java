package dt23.gabbers.service;

import dt23.gabbers.model.Activity;
import dt23.gabbers.model.Participant;
import dt23.gabbers.model.Person;
import dt23.gabbers.DAO.JdbcPersonDAO;
import dt23.gabbers.repository.ConversationRepository;
import dt23.gabbers.repository.PersonRepository;
import dt23.gabbers.repository.WorkshopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService extends CheckService {
    private JdbcPersonDAO jdbcpersonDAO;
    private PersonRepository personRepository;
    private WorkshopRepository workshopRepository;
    private ConversationRepository conversationRepository;

    public PersonService(JdbcPersonDAO jdbcpersonDAO, PersonRepository personRepository, WorkshopRepository workshopRepository, ConversationRepository conversationRepository) {
        this.jdbcpersonDAO = jdbcpersonDAO;
        this.personRepository = personRepository;
        this.workshopRepository = workshopRepository;
        this.conversationRepository = conversationRepository;
    }

    public void addPerson(String username, String firstName, String prefix, String surname, String email, String phoneNumber) {
        if (checkPerson(username, firstName, prefix, surname, email, phoneNumber)){
            personRepository.addPerson(username, firstName, prefix, surname, email, phoneNumber);
        }
    }
    public void addParticipant(Participant participant) {
        if (checkParticipant(participant)) {
            personRepository.addParticipant(participant);
        }
    }

    public void updatePerson(int id,String username, String firstName, String prefix, String surname, String email, String phoneNumber) {
        if (checkPerson(username, firstName, prefix, surname, email, phoneNumber)){
            personRepository.updatePerson(id, username, firstName, prefix, surname, email, phoneNumber);
        }
    }
    public void updateParticipant(Participant participant) {
        if (checkParticipant(participant)) {
            personRepository.updateParticipant(participant);;
        }
    }
    public Optional<Person> getPersonById(int idPerson) {
        return personRepository.getPersonById(idPerson);
    }

    public Optional<Participant> findParticipantById(int participantId) {
        return personRepository.findParticipantById(participantId);
    }

    public List<Person> getAllPersons() {
        return personRepository.getAllPersons();
    }
    public List<Participant> findAllParticipants() {
        return personRepository.findAllParticipants();
    }
    public List<Person> getPersonBySurname(String surName) {
        return personRepository.getPersonBySurname(surName);
    }
    public List<Participant> findParticipantBySurname(String surname) {
        return personRepository.findParticipantBySurname(surname);
    }
    public void deletePerson(int idPerson) {
        personRepository.deletePerson(idPerson);
    }
    public void deleteParticipant(Participant participant) {
        personRepository.deleteParticipant(participant);
    }
    public List<Participant> findParticipantsPerActivity(Activity activity) {
        return workshopRepository.getParticipantsInActivity(activity);
    }



}