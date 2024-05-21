package dt23.gabbers.DAO;

import dt23.gabbers.model.Person;

import java.util.List;
import java.util.Optional;

public interface PersonDAO {
    public int addPerson(Person person, String salt, String hashedPassword);
    public Optional<Person> findPersonById(int personId);
    public List<Person> findAllPersons();
    public void updatePerson(Person person);
    public List<Person> findPersonBySurname(String surname);
    public void deletePerson(int idPerson);
}
