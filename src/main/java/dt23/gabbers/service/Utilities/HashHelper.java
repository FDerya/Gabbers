package dt23.gabbers.service.Utilities;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;


public class HashHelper {
    private final static String SHA_256 = "SHA-256";
    private final static String NO_SUCH_ALGORITHM = "Dit algoritme bestaat niet";

    public static String hash(String password) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SHA_256);
            messageDigest.update(password.getBytes(StandardCharsets.UTF_8));
            byte[] digest = messageDigest.digest();
            return ByteArrayToHexHelper.encodeHexString(digest);
        } catch (NoSuchAlgorithmException e) {
            return NO_SUCH_ALGORITHM;
        }
    }

    public static String hash(String password, String salt) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SHA_256);
            messageDigest.update(salt.getBytes(StandardCharsets.UTF_8));
            messageDigest.update(password.getBytes(StandardCharsets.UTF_8));
            byte[] digest = messageDigest.digest();
            return ByteArrayToHexHelper.encodeHexString(digest);
        } catch (NoSuchAlgorithmException e) {
            return NO_SUCH_ALGORITHM;
        }
    }

    public static String hash(String password, String salt, String pepper) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SHA_256);
            messageDigest.update(salt.getBytes(StandardCharsets.UTF_8));
            messageDigest.update(password.getBytes(StandardCharsets.UTF_8));
            messageDigest.update(pepper.getBytes(StandardCharsets.UTF_8));
            byte[] digest = messageDigest.digest();
            return ByteArrayToHexHelper.encodeHexString(digest);
        } catch (NoSuchAlgorithmException e) {
            return NO_SUCH_ALGORITHM;
        }
    }
}