package dt23.gabbers.repository;

import dt23.gabbers.model.Bus;

import java.util.List;
import java.util.Optional;

public interface BusDAO {
    void save(Bus bus);
    Optional<Bus> findBusById(int idBus);
    List<Bus> findAllBuses();
    void update(Bus bus);
    List<Bus> findBusesByLocation(String location);
}
