package dt23.gabbers.service;

import dt23.gabbers.model.Activity;
import dt23.gabbers.model.Participant;
import dt23.gabbers.repository.JdbcActivityDAO;
import dt23.gabbers.repository.WorkshopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActivityService {
    private JdbcActivityDAO jdbcActivityDAO;
    private WorkshopRepository workshopRepository;

    @Autowired
    public ActivityService(JdbcActivityDAO jdbcActivityDAO, WorkshopRepository workshopRepository) {
        this.jdbcActivityDAO = jdbcActivityDAO;
        this.workshopRepository = workshopRepository;
    }

    public ActivityService(JdbcActivityDAO jdbcActivityDAO) {
        this.jdbcActivityDAO = jdbcActivityDAO;
    }

    public void save(Activity activity) {
        jdbcActivityDAO.save(activity);
    }

    public Optional<Activity> findActivityById(int idActivity) {
        return jdbcActivityDAO.findActivityById(idActivity);
    }

    public List<Activity> findAllActivities() {
        return jdbcActivityDAO.findAllActivity();
    }

    public void update(Activity activity) {
        jdbcActivityDAO.update(activity);
    }

    public void delete(Activity activity) {
        jdbcActivityDAO.delete(activity);
    }

    public List<Activity> findActivityByZipcode(String zipcode) {
        return jdbcActivityDAO.findActivityByZipcode(zipcode);
    }

    public List<Activity> findActivityPerParticipant(Participant participant) {
        return workshopRepository.getActivityPerParticipant(participant);
    }

    public List<Participant> findParticipantsInActivity(Activity activity) {
        return workshopRepository.getParticipantsInActivity(activity);
    }
}
