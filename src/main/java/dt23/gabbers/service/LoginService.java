package dt23.gabbers.service;

import dt23.gabbers.model.LoginDTO;
import dt23.gabbers.repository.JdbcPersonDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
    private HashService hashService;
    private JdbcPersonDAO jdbcPersonDAO;
    private JwtTokenService jwtTokenService;

    @Autowired
    public LoginService(HashService hashService, JdbcPersonDAO jdbcPersonDAO, JwtTokenService jwtTokenService) {
        this.hashService = hashService;
        this.jdbcPersonDAO = jdbcPersonDAO;
        this.jwtTokenService = jwtTokenService;
    }

    public String login(LoginDTO loginDTO) {
        String username = loginDTO.getUsername();
        String password = loginDTO.getPassword();
        String salt = jdbcPersonDAO.getSalt(username);              // Get the salt from the database
        String hashedPassword = hashService.hash(password, salt);   // Hash the given password with the salt
        String existingHash = jdbcPersonDAO.getHash(username);      // Check the hash in the database

        if (existingHash == null || !existingHash.equals(hashedPassword)) {
            return null;
        }

        return jwtTokenService.generateToken(username);
    }
}
