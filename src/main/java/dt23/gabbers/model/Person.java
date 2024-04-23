package dt23.gabbers.model;

import dt23.gabbers.service.Utilities.HashHelper;
import dt23.gabbers.service.Utilities.SaltMaker;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeInfo.*;

@JsonTypeInfo(use = Id.NAME, include = As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Driver.class, name = "chauffeur"),
        @JsonSubTypes.Type(value = Participant.class, name = "deelnemer")
})
public abstract class Person {
    protected static int idPerson;
    protected String username;
    protected String salt = new SaltMaker().generateSalt();
    protected String hash;
    protected String firstName;
    protected String prefix;

    protected String surname;
    protected String email;
    protected String phoneNumber;

    public Person(int idPerson, String username, String password, String firstName, String prefix, String surname, String email, String phoneNumber) {
        this.idPerson = ++idPerson;
        this.username = username;
        this.hash = HashHelper.hash(password, salt);
        this.firstName = firstName;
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

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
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
                ", firstName='" + firstName + '\'' +
                ", prefix='" + prefix + '\'' +
                ", surname='" + surname + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
