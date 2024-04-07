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
    private DataSource dataSource;

@Autowired
    public JdbcBusDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.dataSource = dataSource;
    }

    @Override
    public void save(Bus bus) {
        SimpleJdbcInsert simpleJdbcInsert = new SimpleJdbcInsert(dataSource);
        simpleJdbcInsert.withTableName("Bus")
                .usingGeneratedKeyColumns("idBus");
        simpleJdbcInsert.execute(mapInsertParameters(bus));
    }

    @Override
    public Optional<Bus> findBusById(int idBus) {
        String sql = "SELECT * FROM Bus WHERE idBus = ?";
        List<Bus> buses = jdbcTemplate.query(sql, new Object[]{idBus}, new BusRowMapper());
        if (buses.isEmpty()) {
            return Optional.empty();
        } else {
            return Optional.of(buses.get(0));
        }
    }

    @Override
    public List<Bus> findAllBuses() {
        String sql = "SELECT * FROM Bus";
        return jdbcTemplate.query(sql, new BusRowMapper());
    }

    @Override
    public void update(Bus bus) {

        String sql = "UPDATE Bus SET numberPlateBus = ?, idPerson = ?, capacity = ? WHERE idBus = ?";
        jdbcTemplate.update(sql, bus.getNumberPlateBus(), bus.getIdPerson(), bus.getCapacity());
    }

    @Override
    public List<Bus> findBusesByLocation(String location) {
        String sql = "SELECT * FROM Bus WHERE location = ?";
        return jdbcTemplate.query(sql, new BusRowMapper(), location);
    }

    private Map<String, Object> mapInsertParameters(Bus bus) {
        Map<String, Object> insertParameters = new HashMap<>();
        insertParameters.put("numberPlateBus", bus.getNumberPlateBus());
        insertParameters.put("idPerson", bus.getIdPerson());
        insertParameters.put("capacity", bus.getCapacity());
        return insertParameters;
    }

    private class BusRowMapper implements RowMapper<Bus> {

        @Override
        public Bus mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Bus(rs.getString("numberPlateBus"),
            rs.getInt("idPerson"),
            rs.getInt("capacity"));
        }
    }
}
