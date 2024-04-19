package dt23.gabbers.service;

import dt23.gabbers.model.Bus;
import dt23.gabbers.model.Driver;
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
    private BusRepository busRepository;

    @Autowired
    public BusService(JdbcBusDAO jdbcBusDAO, BusRepository busRepository) {
        this.jdbcBusDAO = jdbcBusDAO;
        this.busRepository = busRepository;
    }

    public void saveBus(Bus bus) {
        jdbcBusDAO.saveBus(bus);

    }

    public Optional<Bus> findBusById(String numberPlateBus) {
        return jdbcBusDAO.findBusById(numberPlateBus);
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

    public List<Bus > findBusPerDriver (Driver driver){
        return busRepository.getBusPerDriver(driver);
    }

    public List<Driver> findDriverPerBus(Bus bus) {
        return busRepository.getDriverPerBus(bus);
    }

}

