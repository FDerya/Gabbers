package dt23.gabbers.controller;

import dt23.gabbers.model.Participant;
import dt23.gabbers.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/registreer")
public class RegisterController {
    private RegistrationService registrationService;

    @Autowired
    public RegisterController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

// TODO

//    @PostMapping("/deelnemer")
//    ResponseEntity<?> registerParticipant(@RequestBody Participant participant) {
//        String result = registrationService.register(participant);
//        if (!result.contains("not")) {
//            URI uri = URI.create(String.format("http://localhost:8080/login/%d", participant.getIdPerson()));
//            return ResponseEntity.created(uri).body(participant);
//        } else {
//            return ResponseEntity.status(HttpStatus.CONFLICT).body(result);
//        }
//    }

    // @PostMapping("/chauffeur")
}
