package dt23.gabbers.repository;


import dt23.gabbers.model.Bus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class JdbcBusDAO implements BusDAO {
    private final JdbcTemplate jdbcTemplate;
    private final DataSource dataSource;

    @Autowired
    public JdbcBusDAO(JdbcTemplate jdbcTemplate, DataSource dataSource) {
        this.jdbcTemplate = jdbcTemplate;
        this.dataSource = dataSource;
    }

    @Override
    public void saveBus(Bus bus) {
        SimpleJdbcInsert simpleJdbcInsert = new SimpleJdbcInsert(dataSource)
                .withTableName("Bus")
                .usingGeneratedKeyColumns("id"); // Assuming you have an auto-generated id column named "id"
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("numberPlateBus", bus.getNumberPlateBus());
        parameters.put("idPerson", bus.getDriver().getIdDriver()); // Assuming getIdDriver() returns the driver id
        parameters.put("capacity", bus.getCapacity());
        simpleJdbcInsert.execute(parameters);
    }

    @Override
    public Optional<Bus> findBusById(String numberPlateBus) {
        String sql = "SELECT * FROM Bus WHERE numberPlateBus = ?";
        List<Bus> buses = jdbcTemplate.query(sql, new Object[]{numberPlateBus}, new BusRowMapper());
        return buses.isEmpty() ? Optional.empty() : Optional.of(buses.get(0));
    }

    @Override
    public List<Bus> findAllBuses() {
        String sql = "SELECT * FROM Bus";
        return jdbcTemplate.query(sql, new BusRowMapper());
    }

    @Override
    public void updateBus(Bus bus) {
        String sql = "UPDATE Bus SET numberPlateBus = ?, idPerson = ?, capacity = ? WHERE numberPlateBus = ?";
        jdbcTemplate.update(sql, bus.getNumberPlateBus(), bus.getDriver().getIdDriver(), bus.getCapacity(), bus.getNumberPlateBus());
    }

    @Override
    public void deleteBus(String numberPlateBus) {
        String sql = "DELETE FROM Bus WHERE numberPlateBus = ?";
        jdbcTemplate.update(sql, numberPlateBus);
    }

    private static class BusRowMapper implements RowMapper<Bus> {
        @Override
        public Bus mapRow(ResultSet rs, int rowNum) throws SQLException {
            Bus result = new Bus(rs.getString("numberPlateBus"),
                    rs.getInt("driver"),
                    rs.getInt("capacity"));

            return result;
        }
    }
}