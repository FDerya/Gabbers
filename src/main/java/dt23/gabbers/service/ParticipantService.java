package dt23.gabbers.service;

import dt23.gabbers.model.Participant;
import dt23.gabbers.repository.JdbcParticipantDAO;
import dt23.gabbers.repository.ParticipantRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParticipantService {
    private JdbcParticipantDAO jdbcParticipantDAO;
    private ParticipantRepository participantRepository;

    public ParticipantService(JdbcParticipantDAO jdbcParticipantDAO, ParticipantRepository participantRepository) {
        this.jdbcParticipantDAO = jdbcParticipantDAO;
        this.participantRepository = participantRepository;
    }

    public void addParticipant(Participant participant) {
       // if (checkParticipant(participant)) {
            participantRepository.addParticipant(participant);
       // }
    }

    public Optional<Participant> findParticipantById(int participantId) {
        return participantRepository.findParticipantById(participantId);
    }

    public List<Participant> findAllParticipants() {
        return jdbcParticipantDAO.findAllParticipants();
    }

    public void updateParticipant(Participant participant) {
        if (checkParticipant(participant)) {
            participantRepository.updateParticipant(participant);;
       }
    }

    public List<Participant> findParticipantBySurname(String surname) {
        return participantRepository.findParticipantBySurname(surname);
    }

    public void deleteParticipant(Participant participant) {
        participantRepository.deleteParticipant(participant);
    }

    private boolean checkParticipant(Participant participant) {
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
