

package dt23.gabbers.model;

import dt23.gabbers.service.Utilities.HashHelper;
import dt23.gabbers.service.Utilities.SaltMaker;

public class Admin {
    // Attributes
    private int idAdmin;
    private String email;
    private String firstname;
    private String prefix;
    private String lastname;

    public Admin(int idAdmin, String email, String firstname, String prefix, String lastname) {
        this.idAdmin = idAdmin;
        this.email = email;
        this.firstname = firstname;
        this.prefix = prefix;
        this.lastname = lastname;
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
}
