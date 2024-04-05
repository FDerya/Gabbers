package dt23.gabbers.repository;

import dt23.gabbers.model.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class JdbcPersonDAO implements PersonDAO{
    JdbcTemplate jdbcTemplate;
    List<Person> personList = new ArrayList<>();


    @Autowired
    public JdbcPersonDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void save(Person person) {


    }

    @Override
    public Person findPersonById(int participantId) {
        return personList.stream()
                .filter(k -> k.getIdPerson() == participantId)
                .findFirst().get();
    }
    @Override
    public List<Person> findAllPersons() {
        return personList;
    }

    @Override
    public void update(Person person) {

    }

    @Override
    public List<Person> findPersonBySurname(String surname) {
        personList.stream()
                .filter(k -> k.getSurName()
                        .equals(surname))
                .findFirst()
                .get();
        return personList;
    }
/*
    private class PersonRowMapper implements RowMapper<Person> {
        @Override
        public Person mapRow(ResultSet resultSet, int rowNumber)
                throws SQLException {
            return new Participant(resultSet.getInt("idPerson"),
                    resultSet.getString("voorletters"),
                    resultSet.getString("voorvoegsels"),
                    resultSet.getString("achternaam"),
                    resultSet.getString("telefoon"));
*/
}
