package dt23.gabbers.service;

import dt23.gabbers.model.Bus;
import dt23.gabbers.model.Driver;
import dt23.gabbers.repository.BusRepository;
import dt23.gabbers.DAO.JdbcBusDAO;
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
        busRepository.saveBus(bus);

    }

    public Optional<Bus> findBusById(String numberPlateBus) {
        return busRepository.findBusById(numberPlateBus);
    }

    public List<Bus> findAllBuses() {
        return busRepository.findAllBuses();
    }

    public void updateBus(Bus bus) {
        busRepository.updateBus(bus);
    }

    public void deleteBus(String numberPlateBus) {
        busRepository.deleteBus(numberPlateBus);

    }

    public List<Bus > findBusPerDriver (Driver driver){
        return busRepository.getBusPerDriver(driver.getIdPerson());
    }

    public Optional<Driver> findDriverById(Bus bus) {
        return busRepository.findDriverById(bus.getDriver().getIdPerson());
    }

}
