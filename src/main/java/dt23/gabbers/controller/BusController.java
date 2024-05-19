package dt23.gabbers.controller;

import dt23.gabbers.model.Bus;
import dt23.gabbers.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

     // Create en Update Bus
    @PutMapping("/createUpdate/{numberPlateBus}")
    ResponseEntity<?> updateCreateBus(@RequestBody Bus bus, @PathVariable("numberPlateBus") String numberPlateBus) {
        Optional<Bus> optionalBus = busService.findBusById(numberPlateBus);
        if (optionalBus.isPresent()) {
            System.out.println("Updating");
            busService.updateBus(bus);
            String msg= "De bus is bijgewerkt, numberplate: " + numberPlateBus;
            return ResponseEntity.ok().body(msg);
        } else {
            System.out.println("Creating");
            busService.saveBus(bus);
            URI uri = URI.create(String.format("http://localhost:8080/bus/%s", bus.getNumberPlateBus()));
            return ResponseEntity.created(uri).body(bus);
        }
    }


    @GetMapping("/{numberPlateBus}")
    public Bus getBusByNumberPlate(@PathVariable String numberPlateBus) {
        return busService.findBusById(numberPlateBus).orElse(null);
    }


    @GetMapping("/all")
    public List<Bus> getAllBuses() {
        return busService.findAllBuses();
    }


    @DeleteMapping("/delete/{numberPlateBus}")
    public void deleteBus(@PathVariable String numberPlateBus) {
        busService.deleteBus(numberPlateBus);
    }


}


