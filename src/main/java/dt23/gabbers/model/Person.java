package dt23.gabbers.model;

public class Person {
    private static int idPerson = 0;
    private String userName;
    private String password;
    private String firstName;
    private String prefix;
    private String surName;
    private String emailadres;
    private String phoneNumber;

    public Person (int idPerson, String userName, String password, String firstName, String prefix, String surName, String emailadres, String phoneNumber){
        this.idPerson = idPerson;
        this.userName = userName;
        this.password = password;
        this.firstName = firstName;
        this.prefix = prefix;
        this.surName = surName;
        this.emailadres = emailadres;
        this.phoneNumber = phoneNumber;
    }
    public Person(){
        this(0,null, null,null, null,null, null, null);
    }

    public static int getIdPerson() {
        return idPerson;
    }

    public void setIdPerson(int idPerson) {
        this.idPerson = idPerson;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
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

    public String getSurName() {
        return surName;
    }

    public void setSurName(String surName) {
        this.surName = surName;
    }

    public String getEmailadres() {
        return emailadres;
    }

    public void setEmailadres(String emailadres) {
        this.emailadres = emailadres;
    }
}
