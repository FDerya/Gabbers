package dt23.gabbers.repository;

import dt23.gabbers.model.Driver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class JdbcDriverDAO implements DriverDAO {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public JdbcDriverDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void addDriver(Driver driver) {
        String sql = "INSERT INTO driver (license, availabilityMonday, availabilityTuesday, " +
                "availabilityWednesday, availabilityThursday, availabilityFriday, idPerson) " +
                "VALUES (?, ?, ?, ?, ?, ?, (SELECT COALESCE(MAX(idPerson), 0) + 1 FROM driver))";

        jdbcTemplate.update(sql, driver.hasLicense(), driver.hasAvailabilityMonday(),
                driver.hasAvailabilityTuesday(), driver.hasAvailabilityWednesday(),
                driver.hasAvailabilityThursday(), driver.hasAvailabilityFriday());
    }

    @Override
    public void updateDriver(Driver driver) {
        String sql = "UPDATE driver SET license = ?, availabilityMonday = ?, availabilityTuesday = ?, " +
                "availabilityWednesday = ?, availabilityThursday = ?, availabilityFriday = ? WHERE idPerson = ?";
        jdbcTemplate.update(sql, driver.hasLicense(), driver.hasAvailabilityMonday(), driver.hasAvailabilityTuesday(),
                driver.hasAvailabilityWednesday(), driver.hasAvailabilityThursday(), driver.hasAvailabilityFriday(),
                driver.getIdDriver());
    }

    @Override
    public Optional<Driver> getDriverById(int idDriver) {
        String sql = "SELECT * FROM driver WHERE idDriver = ?";
        return jdbcTemplate.query(sql, new Object[]{idDriver}, driverRowMapper).stream().findFirst();
    }

    @Override
    public List<Driver> getAllDrivers() {
        String sql = "SELECT * FROM driver";
        return jdbcTemplate.query(sql, driverRowMapper);
    }

    @Override
    public List<Driver> getDriverByAvailability(boolean availability) {
        String sql = "SELECT * FROM driver WHERE availabilityMonday = ? OR availabilityTuesday = ? OR " +
                "availabilityWednesday = ? OR availabilityThursday = ? OR availabilityFriday = ?";
        return jdbcTemplate.query(sql, new Object[]{availability, availability, availability, availability, availability},
                driverRowMapper);
    }

    @Override
    public void deleteDriver(int idDriver) {
        String sql = "DELETE FROM driver WHERE idDriver = :idDriver";
        Map<String, Object> paramMap = Collections.singletonMap("idDriver", idDriver);
        jdbcTemplate.update(sql, paramMap);
    }

    private final RowMapper<Driver> driverRowMapper = (rs, rowNum) -> {
        int idPerson = rs.getInt("idPerson");
        boolean license = rs.getBoolean("license");
        boolean availabilityMonday = rs.getBoolean("availabilityMonday");
        boolean availabilityTuesday = rs.getBoolean("availabilityTuesday");
        boolean availabilityWednesday = rs.getBoolean("availabilityWednesday");
        boolean availabilityThursday = rs.getBoolean("availabilityThursday");
        boolean availabilityFriday = rs.getBoolean("availabilityFriday");
        return new Driver(idPerson, license, availabilityMonday, availabilityTuesday,
                availabilityWednesday, availabilityThursday, availabilityFriday);
    };

}
