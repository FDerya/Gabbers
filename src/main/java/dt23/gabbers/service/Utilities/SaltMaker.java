package dt23.gabbers.service.Utilities;

import java.security.SecureRandom;

public class SaltMaker {
    private final int SALT_MINIMUM_LENGTH = 8;
    private int saltLength;
    SecureRandom secureRNG = new SecureRandom();

    public SaltMaker() {
        setSaltLength(SALT_MINIMUM_LENGTH);
    }
    public SaltMaker(int saltLength) {
        this.saltLength = saltLength;
    }

    public String generateSalt() {
        if (saltLength < SALT_MINIMUM_LENGTH) {
            setSaltLength(SALT_MINIMUM_LENGTH);
        }
        byte[] arr = new byte[saltLength];
        secureRNG.nextBytes(arr);

        return ByteArrayToHexHelper.encodeHexString(arr);
    }

    public void setSaltLength(int saltLength) {
        this.saltLength = saltLength;
    }

}
