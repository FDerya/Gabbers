package dt23.gabbers.DAO;

import dt23.gabbers.model.Bus;
import dt23.gabbers.model.Driver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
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
        String sql = "INSERT INTO Driver (license, availabilityMonday, availabilityTuesday, " +
                "availabilityWednesday, availabilityThursday, availabilityFriday, idPerson) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        jdbcTemplate.update(sql, driver.hasLicense(), driver.hasAvailabilityMonday(),
                driver.hasAvailabilityTuesday(), driver.hasAvailabilityWednesday(),
                driver.hasAvailabilityThursday(), driver.hasAvailabilityFriday(), Driver.getIdPerson());
    }


    @Override
    public void updateDriver(Driver driver) {
        String sql = "UPDATE Driver SET license = ?, availabilityMonday = ?, availabilityTuesday = ?, " +
                "availabilityWednesday = ?, availabilityThursday = ?, availabilityFriday = ? WHERE idPerson = ?";
        jdbcTemplate.update(sql, driver.hasLicense(), driver.hasAvailabilityMonday(), driver.hasAvailabilityTuesday(),
                driver.hasAvailabilityWednesday(), driver.hasAvailabilityThursday(), driver.hasAvailabilityFriday(),
                Driver.getIdPerson());
    }


    @Override
    public Optional<Driver> getDriverById(int idDriver) {
        String sql = "SELECT d.*, p.* FROM Driver d INNER JOIN Person p ON d.idPerson = p.idPerson WHERE d.idPerson = ?";
        List<Driver> drivers = jdbcTemplate.query(sql, new Object[]{idDriver}, driverRowMapper);
        return drivers.isEmpty() ? Optional.empty() : Optional.of(drivers.get(0));
    }


    @Override
    public List<Driver> getAllDrivers() {
        String sql = "SELECT d.*, p.* FROM Driver d INNER JOIN Person p ON d.idPerson = p.idPerson";
        return jdbcTemplate.query(sql, driverRowMapper);
    }

    @Override
    public List<Driver> getDriverByAvailability(boolean availability) {
        String sql = "SELECT d.*, p.* FROM Driver d INNER JOIN Person p ON d.idPerson = p.idPerson " +
                "WHERE availabilityMonday = ? OR availabilityTuesday = ? OR " +
                "availabilityWednesday = ? OR availabilityThursday = ? OR availabilityFriday = ?";
        return jdbcTemplate.query(sql, new Object[]{availability, availability, availability, availability,
                        availability}, driverRowMapper);
    }
    public Optional<Driver> findDriverById(int idDriver) {
        String sql = "SELECT d.*, p.* FROM Driver d INNER JOIN Person p ON d.idPerson = p.idPerson WHERE d.idPerson = ?";
        List<Driver> drivers = jdbcTemplate.query(sql, new Object[]{idDriver}, driverRowMapper);
        return drivers.isEmpty() ? Optional.empty() : Optional.of(drivers.get(0));
    }
    @Override
    public void deleteDriver(int idDriver) {
        String sql = "DELETE FROM Driver WHERE idPerson = ?";
        jdbcTemplate.update(sql, idDriver);
    }
    public Optional<Driver> findDriverById(int idDriver) {
        String sql = "SELECT d.*, p.* FROM Driver d INNER JOIN Person p ON d.idPerson = p.idPerson WHERE d.idPerson = ?";
        List<Driver> drivers = jdbcTemplate.query(sql, new Object[]{idDriver}, driverRowMapper);
        return drivers.isEmpty() ? Optional.empty() : Optional.of(drivers.get(0));
    }


    private final RowMapper<Driver> driverRowMapper = (rs, rowNum) -> {
        int idDriver = rs.getInt("idDriver");
        boolean license = rs.getBoolean("license");
        boolean availabilityMonday = rs.getBoolean("availabilityMonday");
        boolean availabilityTuesday = rs.getBoolean("availabilityTuesday");
        boolean availabilityWednesday = rs.getBoolean("availabilityWednesday");
        boolean availabilityThursday = rs.getBoolean("availabilityThursday");
        boolean availabilityFriday = rs.getBoolean("availabilityFriday");

        String userName = rs.getString("userName");
        String password = rs.getString("password");
        String firstName = rs.getString("firstName");
        String prefix = rs.getString("prefix");
        String surName = rs.getString("surName");
        String email = rs.getString("email");
        String phoneNumber = rs.getString("phoneNumber");

        return new Driver(idDriver, userName, password, firstName, prefix, surName, email, phoneNumber,
                license, availabilityMonday, availabilityTuesday, availabilityWednesday, availabilityThursday,
                availabilityFriday);
    };



}
