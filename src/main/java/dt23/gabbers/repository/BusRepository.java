package dt23.gabbers.repository;

import dt23.gabbers.model.Bus;
import dt23.gabbers.model.Driver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BusRepository {

    private JdbcBusDAO jdbcBusDAO;
    private JdbcDriverDAO jdbcDriverDAO;

    @Autowired
    public BusRepository(JdbcBusDAO jdbcBusDAO, JdbcDriverDAO jdbcDriverDAO){
        this.jdbcBusDAO = jdbcBusDAO;
        this.jdbcDriverDAO = jdbcDriverDAO;
    }

    public List<Bus> getBusPerDriver(Driver driver) {
        return jdbcBusDAO.getBusPerDriver(driver.getIdPerson());
    }

    public List<Driver> getDriverPerBus(Bus bus) {
        return jdbcDriverDAO.getDriverNumberPlateBus(bus.getNumberPlateBus());
    }
}
