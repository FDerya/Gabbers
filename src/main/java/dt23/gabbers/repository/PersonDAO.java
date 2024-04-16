package dt23.gabbers.repository;

import dt23.gabbers.model.Person;

import java.util.List;
import java.util.Optional;

public interface PersonDAO {
    public int addPerson(String userName, String password, String firstName, String prefix, String surname, String email, String phoneNumber);
    public Optional<Person> findPersonById(int personId);
    public List<Person> findAllPersons();
    public void updatePerson(int id, String userName, String password, String firstName, String prefix, String surname, String email, String phoneNumber);
    public List<Person> findPersonBySurname(String surname);
    public void deletePerson(int idPerson);
}
