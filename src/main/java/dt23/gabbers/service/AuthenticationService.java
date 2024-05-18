package dt23.gabbers.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class AuthenticationService {
    private JwtTokenService jwtTokenService;

    @Autowired
    public AuthenticationService(JwtTokenService jwtTokenService) {
        this.jwtTokenService = jwtTokenService;
    }

    // TODO
    // De token moet uit de request header gehaald worden
    public boolean authenticate( String token) {
        return jwtTokenService.isTokenValid(token);
    }

}
