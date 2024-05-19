package dt23.gabbers.service;

import dt23.gabbers.model.Driver;
import dt23.gabbers.model.Participant;
import dt23.gabbers.model.Person;
import dt23.gabbers.repository.AdminRepository;
import dt23.gabbers.repository.PersonRepository;
import dt23.gabbers.service.Utilities.SaltMaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {
    public final static String ERROR_REGISTRATING = "Er is iets mis gegaan tijdens het registreren";
    private PersonRepository personRepository;
    private AdminRepository adminRepository;
    private HashService hashService;

    @Autowired
    public RegistrationService(PersonRepository personRepository, AdminRepository adminRepository, HashService hashService) {
        this.personRepository = personRepository;
        this.adminRepository = adminRepository;
        this.hashService = hashService;
    }

    public String register(Person person, String password) {
        if (checkForDuplicatesInDatabase(person)) {
            String salt = new SaltMaker().generateSalt();
            String hashedPassword = hashService.hash(password, salt);
            if (person instanceof Driver) {
                personRepository.addDriver((Driver) person, salt, hashedPassword);
            } else {
                personRepository.addParticipant((Participant) person, salt, hashedPassword);
            }
            return person.getEmail() + " toegevoegd";
        }
        return ERROR_REGISTRATING;
    }

    private boolean checkForDuplicatesInDatabase(Person person) {
        return !personRepository.findEmail(person.getEmail()) && adminRepository.findAdminByEmail(person.getEmail()).isEmpty();
    }
}