package dt23.gabbers.model;

public class PersonDTO {
    private Person person;
    private String password;

    public PersonDTO(Person person, String password) {
        this.person = person;
        this.password = password;
    }

    public Person getPerson() {
        return person;
    }

    public String getPassword() {
        return password;
    }
}
