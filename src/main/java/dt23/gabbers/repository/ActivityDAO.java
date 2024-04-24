package dt23.gabbers.repository;

import dt23.gabbers.model.Activity;

import java.util.List;
import java.util.Optional;

public interface ActivityDAO {
    public void save(Activity activity);
    public Optional<Activity> findActivityById(int idActivity);
    public List<Activity> findAllActivity();
    public void update(Activity activity);
    public void delete(Activity activity);
    public List<Activity> findActivityByZipcode(String location);
}
