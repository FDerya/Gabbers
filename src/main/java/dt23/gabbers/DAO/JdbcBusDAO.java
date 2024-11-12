package dt23.gabbers.DAO;

import dt23.gabbers.model.Bus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcBusDAO implements BusDAO {
    private final JdbcTemplate jdbcTemplate;


    @Autowired
    public JdbcBusDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;

    }

    @Override
    public void saveBus(Bus bus) {
        String sql = "INSERT INTO Bus (numberPlateBus, idPerson, capacity) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, bus.getNumberPlateBus(), bus.getCapacity());

    }

    @Override
    public Optional<Bus> findBusById(String numberPlateBus) {
        String sql = "SELECT * FROM Bus WHERE numberPlateBus = ?";
        List<Bus> resultList = jdbcTemplate.query(sql, new BusRowMapper(), numberPlateBus);
        if (resultList.isEmpty()) {
            return Optional.empty();
        }else{
            return Optional.of(resultList.get(0));
        }
    }

    public int getDriverId(String numberPlateBus) {
        String sql = "SELECT idPerson FROM Bus WHERE numberPlateBus = ?";
        return jdbcTemplate.queryForObject(sql, Integer.class, numberPlateBus);
    }

    @Override
    public List<Bus> findAllBuses() {
        String sql = "SELECT * FROM Bus";
        return jdbcTemplate.query(sql, new BusRowMapper());
    }

    @Override
    public void updateBus(Bus bus) {
        String sql = "UPDATE Bus SET capacity = ? WHERE numberPlateBus = ?";
        try {
            jdbcTemplate.update(sql, bus.getCapacity(), bus.getNumberPlateBus());
        } catch (DataAccessException e) {
            System.out.println("An error occurred while updating Bus: " + e.getMessage());
        }
    }

    @Override
    public void deleteBus(String numberPlateBus) {
        String sql = "DELETE FROM Bus WHERE numberPlateBus = ?";
        jdbcTemplate.update(sql, numberPlateBus);
    }

    // RowMapper is used to read each row in the ResultSet and convert it into a Bus object.
    private class BusRowMapper implements RowMapper<Bus> {
        @Override
        public Bus mapRow(ResultSet rs, int rowNum) throws SQLException {
            String numberPlateBus = rs.getString("numberPlateBus");
            int capacity = rs.getInt("capacity");

            return new Bus(numberPlateBus, capacity, null);
        }
    }

}
