package dt23.gabbers.repository;

import dt23.gabbers.model.Bus;
import dt23.gabbers.model.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

@Repository
public class JdbcPersonDAO implements PersonDAO {
    JdbcTemplate jdbcTemplate;
    DataSource dataSource;

    @Autowired
    public JdbcPersonDAO(JdbcTemplate jdbcTemplate, DataSource dataSource) {
        this.jdbcTemplate = jdbcTemplate;
        this.dataSource = dataSource;
    }

    @Override
    public void addPerson(Person person) {
        SimpleJdbcInsert simpleJdbcInsert = new SimpleJdbcInsert(dataSource);
        simpleJdbcInsert.withTableName("person");
        simpleJdbcInsert.execute(mapInsertParameters(person));
    }

    @Override
    public Optional<Person> findPersonById(int participantId) {
        String sql = "Select * From person where idPerson = ?";
        List<Person> person = jdbcTemplate.query(sql, new PersonRowMapper(), participantId);
        if (person.isEmpty()) {
            return Optional.empty();
        } else {
            return Optional.of(person.get(0));
        }
    }

    @Override
    public List<Person> findAllPersons() {
        String sql = "Select * From person";
        return jdbcTemplate.query(sql, new PersonRowMapper());
    }

    @Override
    public void updatePerson(Person person) {
        String sql = "UPDATE Person SET userName = ?, password = ?, firstName = ?, prefix = ?, surname = ?, email = ?, phoneNumber = ? WHERE idPerson = ?";
        jdbcTemplate.update(sql, person.getUserName(), person.getPassword(), person.getFirstName(), person.getPrefix(), person.getSurName(), person.getEmailadres(), person.getEmailadres());

    }

    @Override
    public List<Person> findPersonBySurname(String surname) {
        String sql = "Select * From person where surname = ?";
        return jdbcTemplate.query(sql, new PersonRowMapper(), surname);
    }

    @Override
    public void deletePerson(int idPerson) {
        String sql = "DELETE FROM person WHERE idPerson = :idPerson";
        Map<String, Object> paramMap = Collections.singletonMap("idPerson", idPerson);
        jdbcTemplate.update(sql, paramMap);
    }
    private Map<String, Object> mapInsertParameters(Person person) {
        Map<String, Object> insertParameters = new HashMap<>();
        insertParameters.put("username", person.getUserName());
        insertParameters.put("password", person.getPassword());
        insertParameters.put("firstName", person.getFirstName());
        insertParameters.put("prefix", person.getPrefix());
        insertParameters.put("surname", person.getSurName());
        insertParameters.put("email", person.getEmailadres());
        insertParameters.put("phoneNumber", person.getPhoneNumber());
        return insertParameters;
    }
    private class PersonRowMapper implements RowMapper<Person> {
        @Override
        public Person mapRow(ResultSet resultSet, int rowNumber)
                throws SQLException {
            return new Person(resultSet.getInt("idPerson"),
                    resultSet.getString("username"),
                    resultSet.getString("password"),
                    resultSet.getString("firstName"),
                    resultSet.getString("prefix"),
                    resultSet.getString("surname"),
                    resultSet.getString("email"),
                    resultSet.getString("phoneNumber"));

        }
    }
}
