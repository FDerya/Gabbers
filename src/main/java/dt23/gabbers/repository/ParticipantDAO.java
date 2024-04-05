package dt23.gabbers.repository;

import dt23.gabbers.model.Participant;

import java.util.List;

public interface ParticipantDAO {
    public void save(Participant participant);
    public Participant findParticipantById(int participantId);
    public List<Participant> findAllParticipants();
    public void update(Participant participant);
    public List<Participant> findParticipantBySurname(String surname);
}
