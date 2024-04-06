package dt23.gabbers.repository;

import dt23.gabbers.model.Driver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;

@Repository
public class JdbcDriverDAO implements DriverDAO {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public JdbcDriverDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Inserts a new driver record into the database
    @Override
    public void addDriver(Driver driver) {
        String sql = "INSERT INTO driver (idPerson, license, availabilityMonday, availabilityTuesday, " +
                "availabilityWednesday, availabilityThursday, availabilityFriday) VALUES (?, ?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setInt(1, driver.getIdPerson());
            ps.setBoolean(2, driver.isLicense());
            ps.setBoolean(3, driver.isAvailabilityMonday());
            ps.setBoolean(4, driver.isAvailabilityTuesday());
            ps.setBoolean(5, driver.isAvailabilityWednesday());
            ps.setBoolean(6, driver.isAvailabilityThursday());
            ps.setBoolean(7, driver.isAvailabilityFriday());
            return ps;
        });
    }

    // Updates the details of an existing driver in the database
    @Override
    public void updateDriver(Driver driver) {
        String sql = "UPDATE driver SET license = ?, availabilityMonday = ?, availabilityTuesday = ?, " +
                "availabilityWednesday = ?, availabilityThursday = ?, availabilityFriday = ? WHERE idPerson = ?";
        jdbcTemplate.update(sql, driver.isLicense(), driver.isAvailabilityMonday(), driver.isAvailabilityTuesday(),
                driver.isAvailabilityWednesday(), driver.isAvailabilityThursday(), driver.isAvailabilityFriday(),
                driver.getIdPerson());
    }

    // Deletes a driver record from the database based on the given idPerson
    @Override
    public void deleteDriver(int idPerson) {
        String sql = "DELETE FROM driver WHERE idPerson = ?";
        jdbcTemplate.update(sql, idPerson);
    }

    // Retrieves a specific driver record from the database based on the given idPerson
    @Override
    public Driver getDriverById(int idPerson) {
        String sql = "SELECT * FROM driver WHERE idPerson = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{idPerson}, new BeanPropertyRowMapper<>(Driver.class));
    }

    // Retrieves all driver records from the database
    @Override
    public List<Driver> getAllDrivers() {
        String sql = "SELECT * FROM driver";
        return jdbcTemplate.query(sql, driverRowMapper);
    }

    // Converts database rows into Driver objects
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
