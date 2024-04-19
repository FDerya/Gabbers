package dt23.gabbers.service;

import dt23.gabbers.model.Driver;
import dt23.gabbers.model.Participant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {
    HashService hashService;

    @Autowired
    public RegistrationService(HashService hashService) {
        this.hashService = hashService;
    }

    public String register(Driver driver) {
        return null;
    }

    public String register(Participant participant) {
        return null;
    }
}