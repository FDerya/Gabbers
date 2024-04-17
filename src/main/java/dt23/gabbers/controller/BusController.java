package dt23.gabbers.controller;

import dt23.gabbers.model.Bus;
import dt23.gabbers.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bus")
    public class BusController {
    private final BusService busService;

    @Autowired
    public BusController(BusService busService) {
        this.busService = busService;
    }

    @PostMapping("/toevoegen")
    public void addBus(@RequestBody Bus bus) {
        busService.saveBus(bus);
    }

    @GetMapping("/{numberPlateBus}")
    public Bus getBusByNumberPlate(@PathVariable String numberPlateBus) {
        return busService.findBusById(numberPlateBus).orElse(null);
    }


    @GetMapping("/allemaal")
    public List<Bus> getAllBuses() {
        return busService.findAllBuses();
    }

    @PutMapping("/bijwerken/{id}")
    public void updateBus(@RequestBody Bus bus) {
        busService.updateBus(bus);
    }

    @DeleteMapping("/verwijderen/{numberPlateBus}")
    public void deleteBus(@PathVariable String numberPlateBus) {
        busService.deleteBus(numberPlateBus);
    }


}


