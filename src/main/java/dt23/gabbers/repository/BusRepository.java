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
    public BusRepository(JdbcBusDAO jdbcBusDAO, JdbcDriverDAO jdbcDriverDAO) {
        this.jdbcBusDAO = jdbcBusDAO;
        this.jdbcDriverDAO = jdbcDriverDAO;

    }

    public void saveBus(Bus bus) {
        jdbcBusDAO.saveBus(bus);
    }


    /*
    Finds bus through numberPlateBus, if it exists,
    it will find driver assigned to it by numberPlateBus and make it optional driver and set it for the bus.
    */
    public Optional<Bus> findBusById(String numberPlateBus) {
        Optional<Bus> optionalBus = jdbcBusDAO.findBusById(numberPlateBus);
        optionalBus.ifPresent(bus -> {
            int driverId = jdbcBusDAO.getDriverId(bus.getNumberPlateBus());
            System.out.println("Driver id van de bus: " + driverId);
            Optional<Driver> optionalDriver = jdbcDriverDAO.getDriverById(driverId);
            System.out.println(optionalDriver.get());
            bus.setDriver(optionalDriver.get());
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


}