package dt23.gabbers.service;

import dt23.gabbers.model.LoginDTO;
import dt23.gabbers.repository.AdminRepository;
import dt23.gabbers.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
    private AdminRepository adminRepository;
    private HashService hashService;
    private PersonRepository personRepository;
    private JwtTokenService jwtTokenService;

    @Autowired
    public LoginService(HashService hashService, PersonRepository personRepository, JwtTokenService jwtTokenService, AdminRepository adminRepository) {
        this.hashService = hashService;
        this.personRepository = personRepository;
        this.jwtTokenService = jwtTokenService;
        this.adminRepository = adminRepository;
    }

    public String login(LoginDTO loginDTO) {
        String email = loginDTO.getEmail();
        String password = loginDTO.getPassword();
        if (personRepository.findEmail(email)) {
            String salt = personRepository.getSalt(email);              // Get the salt from the database
            String hashedPassword = hashService.hash(password, salt);   // Hash the given password with the salt
            String existingHash = personRepository.getHash(email);      // Check the hash in the database

            if (existingHash == null || !existingHash.equals(hashedPassword)) {
                return null;
            }
            return jwtTokenService.generateToken(email, getRole(email));
        }
        return null;
    }

    public String adminLogin(LoginDTO loginDTO) {
        String email = loginDTO.getEmail();
        String password = loginDTO.getPassword();
        if (adminRepository.findAdminByEmail(email).isPresent()) {
            String salt = adminRepository.getSalt(email);              // Get the salt from the database
            String hashedPassword = hashService.hash(password, salt);   // Hash the given password with the salt
            String existingHash = adminRepository.getHash(email);      // Check the hash in the database

            if (existingHash == null || !existingHash.equals(hashedPassword)) {
                return null;
            }

            return jwtTokenService.generateToken(email, "admin");
        }
        return null;
    }

    // Method retrieves role of logged in user for the JWT. First checks if email exists in person database, then
    // gets the id belonging to emailaddress. Then checks if user is in the participant database.
    // If it is: returns participant, else returns driver
    public String getRole(String email) {
        if (personRepository.findEmail(email)) {
            int id = personRepository.getIdPerson(email);
            return personRepository.getRole(id);
        }
        return null;
    }
}
