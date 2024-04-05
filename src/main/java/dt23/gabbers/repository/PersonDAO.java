package dt23.gabbers.repository;

import dt23.gabbers.model.Person;

import java.util.List;

public interface PersonDAO {
    public void save(Person person);
    public Person findPersonById(int personId);
    public List<Person> findAllPersons();
    public void update(Person person);
    public List<Person> findPersonBySurname(String surname);
}
