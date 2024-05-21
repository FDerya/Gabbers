package dt23.gabbers.service;

import dt23.gabbers.model.Activity;
import dt23.gabbers.model.Driver;
import dt23.gabbers.model.Participant;
import dt23.gabbers.model.Person;
import dt23.gabbers.repository.ConversationRepository;
import dt23.gabbers.repository.PersonRepository;
import dt23.gabbers.repository.WorkshopRepository;
import dt23.gabbers.service.Utilities.SaltMaker;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService extends CheckService {
    private PersonRepository personRepository;
    private WorkshopRepository workshopRepository;
    private ConversationRepository conversationRepository;
    private HashService hashService;

    public PersonService(PersonRepository personRepository, WorkshopRepository workshopRepository, ConversationRepository conversationRepository, HashService hashService) {
        this.personRepository = personRepository;
        this.workshopRepository = workshopRepository;
        this.conversationRepository = conversationRepository;
        this.hashService = hashService;
    }

    public void addParticipant(Participant participant, String salt, String hashedPassword) {
        if (checkParticipant(participant)) {
            personRepository.addParticipant(participant, salt, hashedPassword);
        }
    }

    public void updatePerson(Person person) {
        if (checkPerson(person.getFirstname(), person.getPrefix(), person.getSurname(), person.getEmail(), person.getPhoneNumber())) {
            personRepository.updatePerson(person);
        }
    }
    public void updateParticipant(Participant participant) {
        if (checkParticipant(participant)) {
            personRepository.updateParticipant(participant);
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



    // TODO Wat wordt het wachtwoord van een driver als de admin deze aanmaakt?
    // Driver
    @Transactional
    public void addDriver(Driver driver) {
        String salt = new SaltMaker().generateSalt();
        String hashedPassword = hashService.hash("test", salt);
        personRepository.addDriver(driver, salt, hashedPassword);
    }

    public Optional<Driver> getDriverById(int idDriver) {
        return personRepository.getDriverById(idDriver);
    }

    public List<Driver> getAllDrivers() {
        return personRepository.getAllDrivers();
    }

    @Transactional
    public void updateDriver(Driver driver) {
        personRepository.updateDriver(driver);
    }

    @Transactional
    public void deleteDriver(Driver driver) {
        personRepository.deleteDriver(driver);
    }

    public List<Driver> getAvailabilityByIdPerson(int idPerson, boolean availability) {
        return personRepository.getAvailabilityByIdPerson(idPerson, availability);
    }

    public List<Driver> getDriversByAvailability(String availabilityColumn) {
        return personRepository.getDriversByAvailability(availabilityColumn);
    }
}