package dt23.gabbers.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import dt23.gabbers.service.Utilities.HashHelper;
import dt23.gabbers.service.Utilities.SaltMaker;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeInfo.*;
import org.springframework.stereotype.Component;

@JsonTypeInfo(use = Id.NAME, include = As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Driver.class, name = "chauffeur"),
        @JsonSubTypes.Type(value = Participant.class, name = "deelnemer")
})
@Component
public abstract class Person {
    @JsonProperty("idPerson")
    protected static int idPerson;
    @JsonProperty("username")
    protected String username;
    @JsonProperty("hash")
    protected String hash;
    @JsonProperty("salt")
    protected String salt = new SaltMaker().generateSalt();
    @JsonProperty("firstname")
    protected String firstname;
    @JsonProperty("prefix")
    protected String prefix;
    @JsonProperty("surname")
    protected String surname;
    @JsonProperty("email")
    protected String email;
    @JsonProperty("phoneNumber")
    protected String phoneNumber;

    public Person(int idPerson, String username, String password, String firstname, String prefix, String surname, String email, String phoneNumber) {
        this.idPerson = ++idPerson;
        this.username = username;
        this.hash = HashHelper.hash(password, salt);
        this.firstname = firstname;
        this.prefix = prefix;
        this.surname = surname;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public Person() {
    }

    public int getIdPerson() {
        return idPerson;
    }

    public void setIdPerson(int idPerson) {
        this.idPerson = idPerson;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String userName) {
        this.username = userName;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String password) {
        this.hash = HashHelper.hash(password, this.salt);
    }

    public String getSalt() {
        return salt;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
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

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Person{" +
                "username='" + username + '\'' +
                ", firstName='" + firstname + '\'' +
                ", prefix='" + prefix + '\'' +
                ", surname='" + surname + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
