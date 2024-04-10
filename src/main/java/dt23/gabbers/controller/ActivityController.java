package dt23.gabbers.controller;

import dt23.gabbers.model.Activity;
import dt23.gabbers.service.ActivityService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/activiteit")
public class ActivityController {
    private ActivityService activityService;

    @Autowired
    public ActivityController(ActivityService activityService) {
        this.activityService = activityService;
    }

    @PostMapping()
    public @ResponseBody
    void saveActivity(@RequestBody Activity activity) {
        activityService.save(activity);
    }

    // Create & Update
    @PutMapping("/{id}")
    ResponseEntity<?> putActivity(@RequestBody Activity activity, @PathVariable("id") int id) {
        Optional<Activity> optionalActivity = activityService.findActivityById(id);
        if (optionalActivity.isPresent()) {
            activityService.update(activity);
            return ResponseEntity.ok().body(activity);
        } else {
            activityService.save(activity);
            URI uri = URI.create(String.format("http://localhost:8080/activiteit/%d", activity.getIdActivity()));
            return ResponseEntity.created(uri).body(activity);
        }
    }

    // Read
    @GetMapping("/{code}")
    @ResponseBody Activity getActivityById(@PathVariable("code") int idActivity) {
        Optional<Activity> result = activityService.findActivityById(idActivity);
        if (result.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Activiteit bestaat niet");
        } else {
            Activity activity = result.get();
            activity.setIdActivity(idActivity);
            return activity;
        }
    }

    // Delete
    @DeleteMapping("/{code}")
    public @ResponseBody void deleteActivity(@PathVariable int code) {
        Activity activityToDelete = getActivityById(code);
        activityService.delete(activityToDelete);
    }

    // List
    @GetMapping
    public List<Activity> getAll() {
        return activityService.findAllActivies();
    }

    @GetMapping("/search")
    public List<Activity> getAllByZipcode(@RequestParam("pc") String zipcode) {
        List<Activity> result = activityService.findActivityByZipcode(zipcode);
        if (result.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Geen activiteiten met deze postcode");
        }
        return result;
    }
}
