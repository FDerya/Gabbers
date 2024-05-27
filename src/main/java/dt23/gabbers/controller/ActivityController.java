package dt23.gabbers.controller;

import dt23.gabbers.model.Activity;
import dt23.gabbers.model.Participant;
import dt23.gabbers.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
//@CrossOrigin(origins = {"http://localhost:63342","http://localhost:8080"})
@CrossOrigin
@RequestMapping("/activiteit")
public class ActivityController {
    private final ActivityService activityService;

    @Autowired
    public ActivityController(ActivityService activityService) {
        this.activityService = activityService;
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

    @GetMapping("/{code}/deelnemers")
    public List<Participant> getParticipantsInActivity(@PathVariable("code") int id) {
        Optional<Activity> result = activityService.findActivityById(id);
        if (result.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Geen activiteit gevonden");
        } else {
            return activityService.findParticipantsInActivity(result.get());
        }
    }

    @GetMapping("/{code}/deelnemers/aantal")
    public int getAmountOfParticipants(@PathVariable("code") int id) {
        return getParticipantsInActivity(id).size();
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
        return activityService.findAllActivities();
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
