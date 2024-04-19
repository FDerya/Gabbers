package dt23.gabbers.service.Utilities;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

import java.util.Date;

public class JwtToken {
    private static final String SECRET_KEY = "As235asdgasf;sdgkbhasdlkjgahsdjkghasdvgl3q45l235jweklghjasdilfg235";
    private static final long EXPIRATION_TIME = 86400000;       // 1 day

    public static String generateToken(String username) {
        Date now = new Date();
        Date expiration = new Date(now.getTime() + EXPIRATION_TIME);

        Algorithm algorithm = Algorithm.HMAC256(SECRET_KEY);
        String token = JWT.create()
                .withSubject(username)
                .withIssuedAt(now)
                .withExpiresAt(expiration)
                .sign(algorithm);
        return token;
    }

    public static boolean isTokenExpired(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(SECRET_KEY);
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT jwt = verifier.verify(token);

            Date expirationDate = jwt.getExpiresAt();
            return expirationDate.before(new Date());
        } catch (Exception e) {
            return true;
        }
    }
}
