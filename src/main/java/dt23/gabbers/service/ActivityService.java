package dt23.gabbers.service;

import dt23.gabbers.model.Activity;
import dt23.gabbers.model.Participant;
import dt23.gabbers.repository.ActivityRepository;
import dt23.gabbers.repository.WorkshopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActivityService extends CheckService{
    private ActivityRepository activityRepository;
    private WorkshopRepository workshopRepository;

    @Autowired
    public ActivityService(ActivityRepository activityRepository, WorkshopRepository workshopRepository) {
        this.activityRepository = activityRepository;
        this.workshopRepository = workshopRepository;
    }

    public ActivityService(ActivityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }

    public void save(Activity activity) {

        if (checkActivity(activity)){
            activityRepository.saveActivity(activity);
        }
    }

    public Optional<Activity> findActivityById(int idActivity) {
        return activityRepository.findActivityById(idActivity);
    }

    public List<Activity> findAllActivities() {
        return activityRepository.findAllActivities();
    }

    public void update(Activity activity) {
         if (checkActivity(activity)){
        activityRepository.updateActivity(activity);
    }
    }

    public void delete(Activity activity) {
        activityRepository.deleteActivity(activity);
    }

    public List<Activity> findActivityByZipcode(String zipcode) {
        return activityRepository.findActivitiesByZipcode(zipcode);
    }

    public List<Activity> findActivityPerParticipant(Participant participant) {
        return workshopRepository.getActivityPerParticipant(participant);
    }

    public List<Participant> findParticipantsInActivity(Activity activity) {
        return workshopRepository.getParticipantsInActivity(activity);
    }
}

