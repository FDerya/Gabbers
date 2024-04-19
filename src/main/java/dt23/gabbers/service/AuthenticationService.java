package dt23.gabbers.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class AuthenticationService {
    private HashService hashService;

    @Autowired
    public AuthenticationService(MapDatabase db, MapDatabaseToken dbt, HashService hashService) {
        this.db = db;
        this.dbt = dbt;
        this.hashService = hashService;
    }

    public boolean authenticate(Credentials credentials) {
        String username = credentials.getLoginName();
        String password = credentials.getPassword();
        if (db.findHashByUsername(username) == null) {
            return false;
        } else {
            return db.findHashByUsername(username).equals(hashService.hash(password));
        }
    }

    public boolean authenticate(String token) {
        return dbt.findToken(token);
    }

}
