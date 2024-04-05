package dt23.gabbers.repository;

import dt23.gabbers.model.Activity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class JdbcActivityDAO implements ActivityDAO {
    private JdbcTemplate jdbcTemplate;
    private DataSource dataSource;

    @Autowired
    public JdbcActivityDAO(JdbcTemplate jdbcTemplate, DataSource dataSource) {
        this.jdbcTemplate = jdbcTemplate;
        this.dataSource = dataSource;
    }

    @Override
    public void save(Activity activity) {
        SimpleJdbcInsert simpleJdbcInsert = new SimpleJdbcInsert(dataSource);
        simpleJdbcInsert.withTableName("Activitity");
        simpleJdbcInsert.execute(mapInsertParameters(activity));

    }

    @Override
    public Optional<Activity> findActivityById(int idActivity) {
        String sql = "SELECT * FROM Activity WHERE idActivity = ?";
        List<Activity> resultList = jdbcTemplate.query(sql, new ActivityRowMapper(), idActivity);
        if (resultList.isEmpty()) {
            return Optional.empty();
        } else {
            return Optional.of(resultList.get(0));
        }
    }

    @Override
    public List<Activity> findAllActivity() {
        String sql = "SELECT * FROM Activity";
        return jdbcTemplate.query(sql, new ActivityRowMapper());
    }

    @Override
    public void update(Activity activity) {
        String sql = "UPDATE Activity SET activityName = ?, minimumParticipants = ?, maximumParticipants = ?, " +
                "location = ?, price = ?, startActivity = ?, endActivity = ?, ageCategory = ? " +
                "WHERE idActivity = ?";
        jdbcTemplate.update(sql, activity.getActivityName(), activity.getMinimumParticipants(), activity.getMaximumParticipants(),
                activity.getLocation(), activity.getPrice(), activity.getStartActivity(), activity.getEndActivity(),
                activity.getAgeCategory(), activity.getIdActivity());
    }

    @Override
    public List<Activity> findActivityByLocation(String location) {
        String sql = "SELECT * FROM Activity WHERE location = ?";
        return jdbcTemplate.query(sql, new ActivityRowMapper(), location);
    }

    private Map<String, Object> mapInsertParameters(Activity activity) {
        Map<String, Object> insertParameters = new HashMap<>();
        insertParameters.put("idActivity", activity.getIdActivity());
        insertParameters.put("activityName", activity.getActivityName());
        insertParameters.put("minimumParticipants", activity.getMinimumParticipants());
        insertParameters.put("maximumParticipants", activity.getMaximumParticipants());
        insertParameters.put("location", activity.getLocation());
        insertParameters.put("price", activity.getPrice());
        insertParameters.put("startActivity", activity.getStartActivity());
        insertParameters.put("endActivity", activity.getEndActivity());
        insertParameters.put("ageCategory", activity.getAgeCategory());
        return insertParameters;
    }

    private class ActivityRowMapper implements RowMapper<Activity> {

        @Override
        public Activity mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Activity(rs.getInt("idActivity"),
                    rs.getString("activityName"),
                    rs.getInt("minimumParticipants"),
                    rs.getInt("maximumParticipants"),
                    rs.getString("location"),
                    rs.getDouble("price"),
                    rs.getObject("startActivity", LocalDateTime.class),
                    rs.getObject("endActivity", LocalDateTime.class),
                    rs.getString("ageCategory")
            );
        }
    }
}
