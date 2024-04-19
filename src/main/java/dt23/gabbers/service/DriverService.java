package dt23.gabbers.service;

import dt23.gabbers.model.Driver;
import dt23.gabbers.repository.JdbcDriverDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DriverService {
    private final JdbcDriverDAO jdbcDriverDAO;

    @Autowired
    public DriverService(JdbcDriverDAO jdbcDriverDAO) {
        this.jdbcDriverDAO = jdbcDriverDAO;
    }

    @Transactional
    public void addDriver(Driver driver) { jdbcDriverDAO.addDriver(driver); }

    @Transactional
    public void updateDriver(Driver driver) {
        jdbcDriverDAO.updateDriver(driver);
    }

    public Optional<Driver> getDriverById(int idPerson) {
        return jdbcDriverDAO.getDriverById(idPerson);
    }

    public List<Driver> getAllDrivers() {
        return jdbcDriverDAO.getAllDrivers();
    }

    public List<Driver> getAvailabilityByIdPerson(int idPerson, boolean availability) {
        return jdbcDriverDAO.getAvailabilityByIdPerson(idPerson, availability);
    }

    public List<Driver> getDriversByAvailability(String availabilityColumn){
        return jdbcDriverDAO.getDriversByAvailability(availabilityColumn);
    }

    @Transactional
    public void deleteDriver(int idPerson) throws IllegalArgumentException {
        jdbcDriverDAO.deleteDriver(idPerson);

    }
}