package dt23.gabbers.controller;

import dt23.gabbers.model.Driver;
import dt23.gabbers.model.Participant;
import dt23.gabbers.model.Person;
import dt23.gabbers.model.PersonDTO;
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

    @PostMapping()
    ResponseEntity<?> register(@RequestBody PersonDTO personDTO) {
        // Checken of person wel goed ingevuld is -> moet via checkservice methode die nog gemaakt moet worden.
        Person person = personDTO.getPerson();
        String password = personDTO.getPassword();
        String notRegistered = RegistrationService.ERROR_REGISTRATING;
        String result = registrationService.register(person,password);
        if (!result.contains(notRegistered)) {
            URI uri = URI.create(String.format("http://localhost:8080/login/%d", person.getIdPerson()));
            return ResponseEntity.created(uri).body(person);
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(result);
        }
    }
}
