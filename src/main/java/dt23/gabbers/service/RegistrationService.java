package dt23.gabbers.service;

import dt23.gabbers.model.Driver;
import dt23.gabbers.model.Participant;
import dt23.gabbers.model.Person;
import dt23.gabbers.repository.AdminRepository;
import dt23.gabbers.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {
    public final static String ERROR_REGISTRATING = "Er is iets mis gegaan tijdens het registreren";
    private HashService hashService;
    private PersonRepository personRepository;
    private AdminRepository adminRepository;

    @Autowired
    public RegistrationService(HashService hashService, PersonRepository personRepository, AdminRepository adminRepository) {
        this.hashService = hashService;
        this.personRepository = personRepository;
        this.adminRepository = adminRepository;
    }

    public String register(Person person) {
        if (checkForDuplicatesInDatabase(person)) {
            if (person instanceof Driver) {
                personRepository.addDriver((Driver) person);
            } else {
                personRepository.addParticipant((Participant) person);
            }
            return person.getUsername() + " toegevoegd";
        }
        return ERROR_REGISTRATING;
    }

    public boolean checkForDuplicatesInDatabase(Person person) {
        return !personRepository.findUsername(person.getUsername()) && !adminRepository.findUsername(person.getUsername())
                && !personRepository.findEmail(person.getEmail()) && !adminRepository.findEmail(person.getEmail());
    }
}