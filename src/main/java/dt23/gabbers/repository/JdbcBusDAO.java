package dt23.gabbers.repository;
import dt23.gabbers.model.Bus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
    private final Logger logger = LoggerFactory.getLogger(JdbcBusDAO.class);
    @Autowired
    public JdbcBusDAO(JdbcTemplate jdbcTemplate, DataSource dataSource) {
        this.jdbcTemplate = jdbcTemplate;
        this.dataSource = dataSource;
        logger.info("New JdbcBusDao.");
    }

    @Override
    public void saveBus(Bus bus) {
        SimpleJdbcInsert simpleJdbcInsert = new SimpleJdbcInsert(dataSource)
                .withTableName("Bus")
                .usingGeneratedKeyColumns("numberPlateBus");
        String newPlate = simpleJdbcInsert.executeAndReturnKey(mapInsertParameters(bus)).toString();
        bus.setNumberPlateBus(newPlate);

    }


    @Override
    public Optional<Bus> findBusById(String numberPlateBus) {
        String sql = "SELECT * FROM Bus WHERE numberPlateBus = ?";
        List<Bus> buses = jdbcTemplate.query(sql, new Object[]{numberPlateBus}, new BusRowMapper());
        if(buses.isEmpty()){
            return  Optional.empty();
        }else{
            return Optional.of(buses.get(0));
        }

    }

    @Override
    public List<Bus> findAllBuses() {
        String sql = "SELECT * FROM Bus";
        return jdbcTemplate.query(sql, new BusRowMapper());
    }

    @Override
    public void updateBus(Bus bus) {
        String sql = "UPDATE Bus SET numberPlateBus = ?,idPerson = ?, capacity = ? WHERE numberPlateBus = ?";
        jdbcTemplate.update(sql, bus.getNumberPlateBus(), bus.getIdPerson(),bus.getCapacity(), bus.getNumberPlateBus());
    }

    @Override
    public void deleteBus(String numberPlateBus) {
        String sql = "DELETE FROM Bus WHERE numberPlateBus = ?";
        jdbcTemplate.update(sql, numberPlateBus);
    }
    public Map<String, Object> mapInsertParameters(Bus bus) {
        Map<String, Object> insertParameters = new HashMap<>();
        insertParameters.put("numberPlateBus",bus.getNumberPlateBus());
        insertParameters.put("idPerson",bus.getIdPerson());
        insertParameters.put("capacity",bus.getCapacity());
        return insertParameters;
    }


    private static class BusRowMapper implements RowMapper<Bus> {
        @Override
        public Bus mapRow(ResultSet rs, int rowNum) throws SQLException {
            Bus result = new Bus(rs.getString("numberPlateBus"),
                    rs.getInt("idPerson"),
                    rs.getInt("capacity"));

            return result;
        }
    }
}