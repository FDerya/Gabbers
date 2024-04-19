package dt23.gabbers.service;

import org.springframework.stereotype.Service;

@Service
public class PepperService {
    private final String PEPPER = "ASFJ#%@#KA";

    public PepperService() {
    }

    public String getPepper() {
        return PEPPER;
    }
}
