package dt23.gabbers.repository;

import dt23.gabbers.model.Driver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcDriverDAO implements DriverDAO {
    private final JdbcTemplate jdbcTemplate;
    private final PersonDAO personDAO;
    private static final Logger logger = LoggerFactory.getLogger(JdbcDriverDAO.class);

    @Autowired
    public JdbcDriverDAO(JdbcTemplate jdbcTemplate, PersonDAO personDAO) {
        this.jdbcTemplate = jdbcTemplate;
        this.personDAO = personDAO;
    }

    @Transactional
    @Override
    public void addDriver(Driver driver) {
        try {
            int idPerson = personDAO.addPerson(driver.getUsername(), driver.getPassword(), driver.getFirstname(),
                    driver.getPrefix(), driver.getSurname(), driver.getEmail(), driver.getPhoneNumber());

            String driverSql = "INSERT INTO Driver (idPerson, license, availabilityMonday, availabilityTuesday, " +
                    "availabilityWednesday, availabilityThursday, availabilityFriday) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

            jdbcTemplate.update(driverSql, idPerson, driver.hasLicense(), driver.hasAvailabilityMonday(),
                    driver.hasAvailabilityTuesday(), driver.hasAvailabilityWednesday(),
                    driver.hasAvailabilityThursday(), driver.hasAvailabilityFriday());
        } catch (DataAccessException e) {
            logger.error("Error adding driver to the database", e);
            throw new RuntimeException("Error adding driver to the database", e);
        }
    }

    @Override
    @Transactional
    public void updateDriver(Driver driver) {
        try {
            String sql = "UPDATE Driver SET license = ?, availabilityMonday = ?, availabilityTuesday = ?, " +
                    "availabilityWednesday = ?, availabilityThursday = ?, availabilityFriday = ? " +
                    "WHERE idPerson = ?";

            jdbcTemplate.update(sql, driver.hasLicense(), driver.hasAvailabilityMonday(),
                    driver.hasAvailabilityTuesday(), driver.hasAvailabilityWednesday(),
                    driver.hasAvailabilityThursday(), driver.hasAvailabilityFriday(), driver.getIdPerson());
        } catch (DataAccessException e) {
            logger.error("Error updating driver in the database", e);
            throw new RuntimeException("Error updating driver in the database", e);
        }
    }

    @Override
    public Optional<Driver> getDriverById(int idPerson) {
        try {
            String sql = "SELECT d.*, p.* FROM Driver d INNER JOIN Person p ON d.idPerson = p.idPerson WHERE " +
                    "d.idPerson = ? LIMIT 1";

            return jdbcTemplate.queryForObject(sql, new Object[]{idPerson}, (resultSet, i) -> {
                Driver driver = driverRowMapper.mapRow(resultSet, i);
                return Optional.ofNullable(driver);
            });
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (DataAccessException e) {
            logger.error("Error fetching driver from the database", e);
            throw new RuntimeException("Error fetching driver from the database", e);
        }
    }

    @Override
    public List<Driver> getAllDrivers() {
        try {
            String sql = "SELECT p.*, d.* from Person p INNER JOIN Driver d ON p.idPerson = d.idPerson";

            return jdbcTemplate.query(sql, driverRowMapper);
        } catch (DataAccessException e) {
            logger.error("Error fetching all drivers from the database", e);
            throw new RuntimeException("Error fetching all drivers from the database", e);
        }
    }

    public List<Driver> getAvailabilityByIdPerson(int idPerson, boolean availability) {
        try {
            String sql = "SELECT d.*, p.* FROM Driver d INNER JOIN Person p ON d.idPerson = p.idPerson " +
                    "WHERE d.idPerson = ? AND (" +
                    "availabilityMonday = ? OR " +
                    "availabilityTuesday = ? OR " +
                    "availabilityWednesday = ? OR " +
                    "availabilityThursday = ? OR " +
                    "availabilityFriday = ?)";
            return jdbcTemplate.query(sql, new Object[]{idPerson, availability, availability, availability,
                    availability, availability}, driverRowMapper);
        } catch (DataAccessException e) {
            logger.error("Error fetching availability by idPerson from the database", e);
            throw new RuntimeException("Error fetching availability by idPerson from the database", e);
        }
    }

    public List<Driver> getDriversByAvailability(String availabilityColumn) {
        String sql = "SELECT d.*, p.* FROM Driver d INNER JOIN Person p ON d.idPerson = p.idPerson WHERE d." +
                availabilityColumn + " = ?";
        return jdbcTemplate.query(sql, new Object[]{1}, driverRowMapper);
    }

    @Transactional
    @Override
    public void deleteDriver(int idPerson) {
        try {
            String deletePersonSql = "DELETE FROM Driver WHERE idPerson = ?";
            jdbcTemplate.update(deletePersonSql, idPerson);
        } catch (DataAccessException e) {
            logger.error("Error deleting driver and associated person from the database", e);
            throw new RuntimeException("Error deleting driver and associated person from the database", e);
        }
    }

    private final RowMapper<Driver> driverRowMapper = (rs, rowNum) -> {
        int idPerson = rs.getInt("idPerson") - 1;
        String userName = rs.getString("userName");
        String password = rs.getString("password");
        String firstName = rs.getString("firstName");
        String prefix = rs.getString("prefix");
        String surname = rs.getString("surname");
        String email = rs.getString("email");
        String phoneNumber = rs.getString("phoneNumber");
        boolean license = rs.getBoolean("license");
        boolean availabilityMonday = rs.getBoolean("availabilityMonday");
        boolean availabilityTuesday = rs.getBoolean("availabilityTuesday");
        boolean availabilityWednesday = rs.getBoolean("availabilityWednesday");
        boolean availabilityThursday = rs.getBoolean("availabilityThursday");
        boolean availabilityFriday = rs.getBoolean("availabilityFriday");

        return new Driver(idPerson, userName, password, firstName, prefix, surname,
                email, phoneNumber, license, availabilityMonday, availabilityTuesday,
                availabilityWednesday, availabilityThursday, availabilityFriday);
    };
}