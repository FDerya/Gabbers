package dt23.gabbers.model;

public abstract class Person {
    protected static int idPerson;
    protected String username;
    protected String password;
    protected String firstName;
    protected String prefix;
    protected String surname;
    protected String email;
    protected String phoneNumber;

    public Person (int idPerson, String username, String password, String firstName, String prefix, String surname, String email, String phoneNumber){
        this.idPerson = ++idPerson;
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.prefix = prefix;
        this.surname = surname;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
    public Person(){
        this(0,null, null,null, null,null, null, null);
    }

    @Override
    public String toString() {
        return " username = "+ username +
                ", voornaam = "+firstName+
                ", tussenvoegsel = "+prefix+
                ", achternaam = "+ surname +
                ", email = "+email+
                ", telefoonnummer = "+phoneNumber;
    }

    public static int getIdPerson() {
        return idPerson;
    }

    public void setIdPerson(int idPerson) {
        this.idPerson = idPerson;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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
