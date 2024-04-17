package dt23.gabbers.service;

import dt23.gabbers.model.Bus;
import dt23.gabbers.repository.BusRepository;
import dt23.gabbers.repository.JdbcBusDAO;
import dt23.gabbers.repository.JdbcDriverDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BusService {
    private JdbcBusDAO jdbcBusDAO;
    private JdbcDriverDAO jdbcDriverDAO;

    @Autowired
    public BusService(JdbcBusDAO jdbcBusDAO ,JdbcDriverDAO jdbcDriverDAO) {
        this.jdbcBusDAO = jdbcBusDAO;
        this.jdbcDriverDAO =jdbcDriverDAO;
    }

    public void saveBus(Bus bus) {
        jdbcBusDAO.saveBus(bus);
       if (bus.getDriver() != null) {
           jdbcDriverDAO.addDriver(bus.getDriver());
     }
    }
    public Optional<Bus> findBusById(String numberPlateBus) {
        return jdbcBusDAO.findBusById(numberPlateBus);
    }

    public List<Bus> findAllBuses() {
        return jdbcBusDAO.findAllBuses();
    }

    public void updateBus(Bus bus) {
        if (bus.getDriver() != null) {
            jdbcDriverDAO.updateDriver(bus.getDriver());
            jdbcBusDAO.updateBus(bus);
        }
    }
    public void deleteBus(String numberPlateBus) {
        jdbcBusDAO.deleteBus(numberPlateBus);
    }

}





