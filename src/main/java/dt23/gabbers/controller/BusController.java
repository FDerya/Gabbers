package dt23.gabbers.controller;

import dt23.gabbers.model.Bus;
import dt23.gabbers.model.Driver;
import dt23.gabbers.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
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

    @PostMapping("/add")
    public ResponseEntity<?> addBus(@RequestBody Bus bus) {
        busService.saveBus(bus);
        URI uri = URI.create(String.format("http://localhost:8080/bus/%s", bus.getNumberPlateBus()));
        return ResponseEntity.created(uri).body(bus);
    }

    @GetMapping("/{numberPlateBus}")
    public Bus getBusByNumberPlate(@PathVariable String numberPlateBus) {
        return busService.findBusById(numberPlateBus).orElse(null);
    }

    @GetMapping("/{numberPlateBus}/chauffeur")
    public Optional<Driver> getDriverPerBus(@PathVariable("numberPlateBus") String numberPlateBus) {
        Optional<Bus> result = busService.findBusById(numberPlateBus);
        if (result.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Geen gevonden");
        } else {
            return busService.findDriverById(result.get());
        }
    }

    @GetMapping("/all")
    public List<Bus> getAllBuses() {
        return busService.findAllBuses();
    }

    @PutMapping("/update")
    public void updateBus(@RequestBody Bus bus) {
        busService.updateBus(bus);
    }

    @DeleteMapping("/delete/{numberPlateBus}")
    public void deleteBus(@PathVariable String numberPlateBus) {
        busService.deleteBus(numberPlateBus);
    }


}


