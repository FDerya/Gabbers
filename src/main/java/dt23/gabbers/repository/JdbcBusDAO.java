package dt23.gabbers.repository;

import dt23.gabbers.model.Bus;
import dt23.gabbers.model.Driver;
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
                .usingGeneratedKeyColumns("numberPlateBus");
        String newNumberPlateBus = simpleJdbcInsert.executeAndReturnKey(mapInsertParameters(bus)).toString();
        bus.setNumberPlateBus(newNumberPlateBus);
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
        jdbcTemplate.update(sql, bus.getNumberPlateBus(), bus.getDriver().getIdPerson(), bus.getCapacity(), bus.getNumberPlateBus());
    }

    @Override
    public void deleteBus(String numberPlateBus) {
        String sql = "DELETE FROM Bus WHERE numberPlateBus = ?";
        jdbcTemplate.update(sql, numberPlateBus);
    }
    public  List<Bus> getBusPerDriver (int idPerson){
        String sql = "SELECT * FROM Bus b JOIN Driver d on b.numberPlateBus = WHERE idPerson =?";
        return jdbcTemplate.query(sql, new BusRowMapper(), idPerson);

    }

    private Map<String, Object> mapInsertParameters(Bus bus) {
        Map<String, Object> insertParameters = new HashMap<>();
        insertParameters.put("numberPlateBus", bus.getNumberPlateBus());
        insertParameters.put("idPerson", bus.getDriver().getIdPerson());
        insertParameters.put("capacity", bus.getCapacity());
        return insertParameters;
    }

    private class BusRowMapper implements RowMapper<Bus> {
        @Override
        public Bus mapRow(ResultSet rs, int rowNum) throws SQLException {
            String numberPlateBus = rs.getString("numberPlateBus");
            int capacity = rs.getInt("capacity");
            Driver driver = null;
            return new Bus(numberPlateBus, driver, capacity);
        }
    }
}
