package dt23.gabbers.controller;

import dt23.gabbers.model.Bus;
import dt23.gabbers.model.Driver;
import dt23.gabbers.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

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

    @GetMapping("/all")
    public List<Bus> getAllBuses() {
        return busService.findAllBuses();
    }

    @PutMapping("/update/{id}")
    public void updateBus(@RequestBody Bus bus) {
        busService.updateBus(bus);
    }


    @GetMapping("/{numberPlateBus}/chauffeur")
    public List<Driver> getDriversForBus(@PathVariable String numberPlateBus) {
        Optional<Bus> bus = busService.findBusById(numberPlateBus);
        if (bus.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Bus niet gevonden!");
        } else {
            return busService.findDriverPerBus(bus.get());
        }
    }

    @DeleteMapping("/verwijder/{numberPlateBus}")
    public void deleteBus(@PathVariable String numberPlateBus) {
        busService.deleteBus(numberPlateBus);
    }


}


