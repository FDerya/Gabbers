package dt23.gabbers.service;

import dt23.gabbers.model.Bus;
import dt23.gabbers.repository.JdbcBusDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BusService {

    private JdbcBusDAO jdbcBusDAO;


    @Autowired
    public BusService(JdbcBusDAO jdbcBusDAO){
        this.jdbcBusDAO = jdbcBusDAO;

    }

    public void saveBus(Bus bus){
        jdbcBusDAO.saveBus(bus);
    }

    public Optional<Bus> findBusById(String numberPlateBus){
        return jdbcBusDAO.findBusById(numberPlateBus);
    }

    public  List<Bus>findAllBuses(){
        return jdbcBusDAO.findAllBuses();
    }

    public void updateBus(Bus bus){
        jdbcBusDAO.updateBus(bus);

    }
    //delete
    public void deleteBus(String numberPlateBus){
        jdbcBusDAO.deleteBus(numberPlateBus);
    }
    public List<Bus> findBusesByLocation(String location){
        return jdbcBusDAO.findBusesByLocation(location);
    }
}





