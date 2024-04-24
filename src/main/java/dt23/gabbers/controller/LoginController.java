package dt23.gabbers.controller;

import dt23.gabbers.model.LoginDTO;
import dt23.gabbers.repository.PersonRepository;
import dt23.gabbers.service.LoginService;
import jakarta.servlet.http.HttpServletResponse;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/login")
public class LoginController {
    private final PersonRepository personRepository;
    private LoginService loginService;

    @Autowired
    public LoginController(LoginService loginService, PersonRepository personRepository) {
        this.loginService = loginService;
        this.personRepository = personRepository;
    }

    @PostMapping
    ResponseEntity<?> login(@RequestBody LoginDTO loginDTO) {
        String result = loginService.login(loginDTO);
        return getResponseEntity(loginDTO, result);
    }

    @PostMapping("/admin")
    ResponseEntity<?> adminLogin(@RequestBody LoginDTO loginDTO) {
        String result = loginService.adminLogin(loginDTO);
        return getResponseEntity(loginDTO, result);
    }

    @NotNull
    private ResponseEntity<?> getResponseEntity(@RequestBody LoginDTO loginDTO, String result) {
        if (result != null) {
            String responseBody = "Welkom " + loginDTO.getUsername();
            return ResponseEntity.status(HttpStatus.OK)
                    .header("Authorization", "JWT " + result)
                    .body(responseBody);
        } else {
            String message = "Login niet geslaagd";
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(message);
        }
    }
}
