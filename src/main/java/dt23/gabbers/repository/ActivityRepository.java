package dt23.gabbers.repository;

import dt23.gabbers.DAO.JdbcActivityDAO;
import dt23.gabbers.model.Activity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ActivityRepository {
    private JdbcActivityDAO jdbcActivityDAO;

    public ActivityRepository(JdbcActivityDAO jdbcActivityDAO) {
        this.jdbcActivityDAO = jdbcActivityDAO;
    }

    public void saveActivity(Activity activity){
        jdbcActivityDAO.save(activity);
    }
    public Optional<Activity> findActivityById(int idActivity){
        return jdbcActivityDAO.findActivityById(idActivity);
    }
    public List<Activity> findAllActivities(){
        return jdbcActivityDAO.findAllActivity();
    }
    public void updateActivity(Activity activity){
        jdbcActivityDAO.update(activity);
    }
    public void deleteActivity(Activity activity){
        jdbcActivityDAO.delete(activity);
    }
    public List<Activity> findActivitiesByZipcode(String location){
        return jdbcActivityDAO.findActivityByZipcode(location);
    }


}
