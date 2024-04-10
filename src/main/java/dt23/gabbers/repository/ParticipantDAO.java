package dt23.gabbers.repository;

import dt23.gabbers.model.Participant;

import java.util.List;
import java.util.Optional;

public interface ParticipantDAO {
    public void addParticipant(Participant participant);
    public Optional<Participant> findParticipantById(int participantId);
    public List<Participant> findAllParticipants();
    public void updateParticipant(Participant participant);
    public List<Participant> findParticipantBySurname(String surname);
    public void deleteParticipant(Participant participant);
}
