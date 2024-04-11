package dt23.gabbers.repository;

import dt23.gabbers.model.Bus;

import java.util.List;
import java.util.Optional;

public interface BusDAO {
    void saveBus(Bus bus);

    Optional<Bus> findBusById(String numberPlateBus);

    List<Bus> findAllBuses();

    void updateBus(Bus bus);
//delete
    void deleteBus(String numberPlateBus);

    List<Bus> findBusesByLocation(String location);
}
