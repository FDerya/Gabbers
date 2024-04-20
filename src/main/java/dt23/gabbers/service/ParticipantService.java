package dt23.gabbers.service;

import dt23.gabbers.model.Activity;
import dt23.gabbers.model.Participant;
import dt23.gabbers.DAO.JdbcParticipantDAO;
import dt23.gabbers.repository.PersonRepository;
import dt23.gabbers.repository.WorkshopRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParticipantService {
    private JdbcParticipantDAO jdbcParticipantDAO;
    private PersonRepository personRepository;
    private WorkshopRepository workshopRepository;


    public ParticipantService(JdbcParticipantDAO jdbcParticipantDAO, PersonRepository personRepository, WorkshopRepository workshopRepository) {
        this.jdbcParticipantDAO = jdbcParticipantDAO;
        this.personRepository = personRepository;
        this.workshopRepository = workshopRepository;
    }

    public void addParticipant(Participant participant) {
        if (checkParticipant(participant)) {
            personRepository.addParticipant(participant);
        }
    }

    public Optional<Participant> findParticipantById(int participantId) {
        return personRepository.findParticipantById(participantId);
    }

    public List<Participant> findAllParticipants() {
        return jdbcParticipantDAO.findAllParticipants();
    }

    public void updateParticipant(Participant participant) {
        if (checkParticipant(participant)) {
            personRepository.updateParticipant(participant);;
       }
    }

    public List<Participant> findParticipantBySurname(String surname) {
        return personRepository.findParticipantBySurname(surname);
    }

    public List<Participant> findParticipantsPerActivity(Activity activity) {
        return workshopRepository.getParticipantsInActivity(activity);
    }

    public void deleteParticipant(Participant participant) {
        personRepository.deleteParticipant(participant);
    }

    boolean checkParticipant(Participant participant) {
        return (checkZipCode(participant) && checkHouseNumber(participant) && checkAgeCategory(participant));
    }

    private boolean checkZipCode(Participant participant) {
        return participant.getZipCode().matches("[1-9]{1}[0-9]{3}[a-zA-Z]{2}");
    }

    private boolean checkHouseNumber(Participant participant) {
        return participant.getHouseNumber().matches("[1-9]\\d*(\\s*[-/]\\s*[1-9]\\d*)?(\\s?[a-zA-Z])?");
}

    private boolean checkAgeCategory(Participant participant){
        if (participant.getAgeCategory().equals("onderbouw")){
            if (participant.getAgeCategory().equals("bovenbouw")){
                return participant.getAgeCategory().equals("senioren");
            }
        }
        return false;
    }
}
