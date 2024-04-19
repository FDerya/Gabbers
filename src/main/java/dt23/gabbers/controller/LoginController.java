package dt23.gabbers.controller;

import dt23.gabbers.model.LoginDTO;
import dt23.gabbers.service.LoginService;
import jakarta.servlet.http.HttpServletResponse;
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
    private LoginService loginService;

    @Autowired
    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping
    ResponseEntity<?> login(@RequestBody LoginDTO loginDTO, HttpServletResponse response) {
        String result = loginService.login(loginDTO);
        if (result != null) {
            URI uri = URI.create(String.format("http://localhost:8080/login/%s", loginDTO.getUsername()));
            String responseBody = "Welkom " + loginDTO.getUsername();
            response.setHeader("Authorization", "Bearer " + result);
            return ResponseEntity.created(uri).body(responseBody);
        } else {
            String message = "Login niet geslaagd";
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(message);
        }
    }
}
