package dt23.gabbers.service;

import dt23.gabbers.model.Participant;
import dt23.gabbers.repository.JdbcParticipantDAO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParticipantService {
    private JdbcParticipantDAO jdbcParticipantDAO;
    public void addParticipant(Participant participant){}
    public Optional<Participant> findParticipantById(int participantId){
        return jdbcParticipantDAO.findParticipantById(participantId);
    }
    public List<Participant> findAllParticipants(){
        return jdbcParticipantDAO.findAllParticipants();
    }
    public void updateParticipant(Participant participant){
        jdbcParticipantDAO.updateParticipant(participant);
    }
    public List<Participant> findParticipantBySurname(String surname){
        return jdbcParticipantDAO.findParticipantBySurname(surname);
    }
    public void deleteParticipant(Participant participant){
        jdbcParticipantDAO.deleteParticipant(participant);
    }
}
