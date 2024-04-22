package dt23.gabbers.repository;

import dt23.gabbers.DAO.JdbcActivityDAO;
import dt23.gabbers.DAO.JdbcParticipantDAO;
import dt23.gabbers.model.Activity;
import dt23.gabbers.model.Participant;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class WorkshopRepository {
    private JdbcParticipantDAO jdbcParticipantDAO;
    private JdbcActivityDAO jdbcActivityDAO;

    public WorkshopRepository(JdbcParticipantDAO jdbcParticipantDAO, JdbcActivityDAO jdbcActivityDAO) {
        this.jdbcParticipantDAO = jdbcParticipantDAO;
        this.jdbcActivityDAO = jdbcActivityDAO;
    }


    // Lists
    public List<Activity> getActivityPerParticipant(Participant participant) {
        return jdbcActivityDAO.getActivityPerParticipant(participant.getIdPerson());
    }

    public List<Participant> getParticipantsInActivity(Activity activity) {
        return jdbcParticipantDAO.getParticipantByActivityId(activity.getIdActivity());
    }
}
