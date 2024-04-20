package dt23.gabbers.service;

import dt23.gabbers.model.Driver;
import dt23.gabbers.model.Participant;
import dt23.gabbers.repository.DriverDAO;
import dt23.gabbers.repository.ParticipantDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {
    private HashService hashService;
    private DriverDAO driverDAO;
    private ParticipantDAO participantDAO;

    @Autowired
    public RegistrationService(HashService hashService, DriverDAO driverDAO, ParticipantDAO participantDAO) {
        this.hashService = hashService;
        this.driverDAO = driverDAO;
        this.participantDAO = participantDAO;
    }

    // TODO
    public String register(Driver driver) {
        return null;
    }

    // TODO
    public String register(Participant participant) {
        return null;
    }
}