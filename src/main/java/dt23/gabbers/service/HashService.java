package dt23.gabbers.service;

import dt23.gabbers.service.Utilities.HashHelper;
import dt23.gabbers.service.Utilities.SaltMaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HashService {
    private final int DEFAULT_ROUNDS = 3;
    PepperService pepperService;
    private int rounds;

    @Autowired
    public HashService(PepperService pepperService) {
        this.pepperService = pepperService;
    }

    public HashService(PepperService pepperService, int rounds) {
        this.pepperService = pepperService;
        this.rounds = rounds;
    }

    public String hash(String password) {
        if (this.rounds < DEFAULT_ROUNDS) {
            setRounds(DEFAULT_ROUNDS);
        }
        return hash(password, this.rounds);
    }

    public String hash(String password, String salt) {
        if (this.rounds < DEFAULT_ROUNDS) {
            setRounds(DEFAULT_ROUNDS);
        }
        return hash(password, salt, this.rounds);
    }

    private String hash(String password, long rounds) {
        return processRounds(password, new SaltMaker().generateSalt(), pepperService.getPepper(), rounds);
    }

    private String hash(String password, String salt, long rounds) {
        return processRounds(password, salt, pepperService.getPepper(), rounds);
    }

    private String processRounds(String password, String salt, String pepper, long rounds) {
        if (rounds <= 0) {
            return HashHelper.hash(password, salt, pepper);
        } else {
            String hashedPassword = HashHelper.hash(password, salt, pepper);
            return processRounds(hashedPassword, salt, pepper, rounds - 1);
        }
    }

    public void setRounds(int rounds) {
        this.rounds = rounds;
    }
}
