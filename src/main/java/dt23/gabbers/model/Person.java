package dt23.gabbers.model;

import dt23.gabbers.service.Utilities.SaltMaker;

public abstract class Person {
    protected static int idPerson;
    protected String username;
    protected String hash;
    protected String salt;
    protected String firstName;
    protected String prefix;

    protected String surname;
    protected String email;
    protected String phoneNumber;

    public Person(int idPerson, String username, String hash, String salt, String firstName, String prefix, String surname, String email, String phoneNumber) {
        this.idPerson = ++idPerson;
        this.username = username;
        this.hash = hash;
        this.salt = salt;
        this.firstName = firstName;
        this.prefix = prefix;
        this.surname = surname;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public Person() {
        this(0, null, null, null, null, null, null, null);
    }

    public int getIdPerson() {
        return idPerson;
    }

    public void setIdPerson(int idPerson) {
        this.idPerson = idPerson;
    }

    public String getUserName() {
        return username;
    }

    public void setUserName(String userName) {
        this.username = userName;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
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
}
