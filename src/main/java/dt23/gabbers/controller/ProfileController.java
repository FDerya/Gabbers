package dt23.gabbers.controller;

import dt23.gabbers.service.ActivityService;
import dt23.gabbers.service.ConversationService;
import dt23.gabbers.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/profiel")
public class ProfileController {
    private PersonService personService;
    private ActivityService activityService;

    @Autowired
    public ProfileController(PersonService personService, ActivityService activityService) {
        this.personService = personService;
        this.activityService = activityService;
    }

    // Participant
        // Read

        // Update

        // Delete

        // List

    // Driver
        // Read

        // Update

        // Delete

        // List

    // Activity
        // Read

        // Update

        // Delete

        // List

    // Conversation

}
