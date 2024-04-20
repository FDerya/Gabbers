package dt23.gabbers.service;

import dt23.gabbers.model.LoginDTO;
import dt23.gabbers.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
    private HashService hashService;
    private PersonRepository personRepository;
    private JwtTokenService jwtTokenService;

    @Autowired
    public LoginService(HashService hashService, PersonRepository personRepository, JwtTokenService jwtTokenService) {
        this.hashService = hashService;
        this.personRepository = personRepository;
        this.jwtTokenService = jwtTokenService;
    }

    public String login(LoginDTO loginDTO) {
        String username = loginDTO.getUsername();
        String password = loginDTO.getPassword();
        String salt = personRepository.getSalt(username);              // Get the salt from the database
        String hashedPassword = hashService.hash(password, salt);   // Hash the given password with the salt
        String existingHash = personRepository.getHash(username);      // Check the hash in the database

        if (existingHash == null || !existingHash.equals(hashedPassword)) {
            return null;
        }

        return jwtTokenService.generateToken(username);
    }
}
