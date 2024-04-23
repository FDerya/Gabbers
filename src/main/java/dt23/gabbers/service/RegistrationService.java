package dt23.gabbers.service;

import dt23.gabbers.model.Driver;
import dt23.gabbers.model.Participant;
import dt23.gabbers.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {
    private HashService hashService;
    private PersonRepository personRepository;

    @Autowired
    public RegistrationService(HashService hashService, PersonRepository personRepository) {
        this.hashService = hashService;
        this.personRepository = personRepository;
    }

    // TODO
    public String register(Driver driver) {
        return null;
    }

    // TODO
    public String register(Participant participant) {
        personRepository.addParticipant(participant);
        return "Gelukt";
    }
}