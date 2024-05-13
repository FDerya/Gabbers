package dt23.gabbers.DAO;

import dt23.gabbers.model.Bus;
import dt23.gabbers.model.Driver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class JdbcBusDAO implements BusDAO {
    private final JdbcTemplate jdbcTemplate;

    private JdbcDriverDAO jdbcDriverDAO;
    private final DataSource dataSource;

    @Autowired
    public JdbcBusDAO(JdbcTemplate jdbcTemplate, DataSource dataSource, JdbcDriverDAO jdbcDriverDAO) {
        this.jdbcTemplate = jdbcTemplate;
        this.dataSource = dataSource;
        this.jdbcDriverDAO = jdbcDriverDAO;
    }

    @Override
    public void saveBus(Bus bus) {
            String sql = "INSERT INTO Bus (numberPlateBus, idPerson, capacity) VALUES (?, ?, ?)";
            jdbcTemplate.update(sql, bus.getNumberPlateBus(), bus.getDriver().getIdPerson(), bus.getCapacity());
        }

        @Override
    public Optional<Bus> findBusById(String numberPlateBus) {
        String sql = "SELECT * FROM Bus WHERE numberPlateBus = ?";
        List<Bus> resultList = jdbcTemplate.query(sql, new BusRowMapper(), numberPlateBus);
        return resultList.isEmpty() ? Optional.empty() : Optional.of(resultList.get(0));
    }

    @Override
    public List<Bus> findAllBuses() {
        String sql = "SELECT * FROM Bus";
        return jdbcTemplate.query(sql, new BusRowMapper());
    }

    @Override
    public void updateBus(Bus bus) {
        String sql = "UPDATE Bus SET numberPlateBus = ?, idPerson = ?, capacity = ? WHERE numberPlateBus = ?";
        try {
            jdbcTemplate.update(sql, bus.getNumberPlateBus(), bus.getDriver().getIdPerson(), bus.getCapacity(), bus.getNumberPlateBus());
        } catch (DataAccessException e) {
            if (e.getCause() instanceof SQLIntegrityConstraintViolationException) {
                System.out.println("Foreign key constraint violation occurred while updating Bus.");
            } else {
                System.out.println("An error occurred while updating Bus: " + e.getMessage());
            }
        }
    }


    @Override
    public void deleteBus(String numberPlateBus) {
        String sql = "DELETE FROM Bus WHERE numberPlateBus = ?";
        jdbcTemplate.update(sql, numberPlateBus);
    }

//Ik heb het gebruikt om JDBC-query results te converteren naar Java objecten
    private class BusRowMapper implements RowMapper<Bus> {
        @Override
        public Bus mapRow(ResultSet rs, int rowNum) throws SQLException {
            String numberPlateBus = rs.getString("numberPlateBus");
            int capacity = rs.getInt("capacity");
            int driverId = rs.getInt("idPerson");

            Optional<Driver> optionalDriver = jdbcDriverDAO.getDriverById(driverId);

            Driver driver = optionalDriver.orElse(null);

            return new Bus(numberPlateBus, driver, capacity);
        }
    }
}
