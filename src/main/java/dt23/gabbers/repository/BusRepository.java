package dt23.gabbers.repository;

import dt23.gabbers.DAO.JdbcBusDAO;
import dt23.gabbers.DAO.JdbcDriverDAO;
import dt23.gabbers.model.Bus;
import dt23.gabbers.model.Driver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BusRepository {

    private JdbcBusDAO jdbcBusDAO;
    private JdbcDriverDAO jdbcDriverDAO;

    @Autowired
    public BusRepository(JdbcBusDAO jdbcBusDAO, JdbcDriverDAO jdbcDriverDAO){
        this.jdbcBusDAO = jdbcBusDAO;
        this.jdbcDriverDAO = jdbcDriverDAO;

    }
    public void saveBus(Bus bus) {
        jdbcBusDAO.saveBus(bus);
    }


    public Optional<Bus> findBusById(String numberPlateBus) {
        Optional<Bus> optionalBus = jdbcBusDAO.findBusById(numberPlateBus);
        optionalBus.ifPresent(bus -> {
            Optional<Driver> optionalDriver = jdbcDriverDAO.findDriverById(bus.getDriver().getIdPerson());
            optionalDriver.ifPresent(bus::setDriver);
        });
        return optionalBus;
    }

    public List<Bus> findAllBuses() {
        return jdbcBusDAO.findAllBuses();
    }

    public void updateBus(Bus bus) {
        jdbcBusDAO.updateBus(bus);
    }

    public void deleteBus(String numberPlateBus) {
        jdbcBusDAO.deleteBus(numberPlateBus);
    }

    public List<Bus> getBusPerDriver(int idPerson) {
        return jdbcBusDAO.getBusPerDriver(idPerson);
    }

    public Optional<Driver> findDriverById(int idDriver) {
        return jdbcDriverDAO.findDriverById(idDriver);
    }
}