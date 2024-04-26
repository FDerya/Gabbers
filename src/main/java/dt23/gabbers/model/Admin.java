

package dt23.gabbers.model;

import dt23.gabbers.service.Utilities.HashHelper;
import dt23.gabbers.service.Utilities.SaltMaker;

public class Admin {
    // Attributes
    private int idAdmin;
    private String email;
    private String hash;
    private String firstname;
    private String prefix;
    private String lastname;
    private String salt;

    public Admin(int idAdmin, String email, String password, String firstname, String prefix, String lastname) {
        this.idAdmin = idAdmin;
        this.email = email;
        this.salt = new SaltMaker().generateSalt();
        this.hash = HashHelper.hash(password, salt);
        this.firstname = firstname;
        this.prefix = prefix;
        this.lastname = lastname;
    }

    public Admin(int idAdmin, String email, String hash, String firstname, String prefix, String lastname, String salt) {
        this.idAdmin = idAdmin;
        this.email = email;
        this.hash = hash;
        this.firstname = firstname;
        this.prefix = prefix;
        this.lastname = lastname;
        this.salt = salt;
    }

    public int getIdAdmin() {
        return idAdmin;
    }

    public void setIdAdmin(int idAdmin) {
        this.idAdmin = idAdmin;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String password) {
        this.hash = HashHelper.hash(password, salt);
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }
}



