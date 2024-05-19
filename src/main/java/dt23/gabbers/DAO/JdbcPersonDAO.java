package dt23.gabbers.DAO;

import dt23.gabbers.model.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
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
    public int addPerson(Person person, String salt, String hashedPassword) {
        SimpleJdbcInsert simpleJdbcInsert = new SimpleJdbcInsert(dataSource);
        return simpleJdbcInsert.withTableName("Person")
                .usingGeneratedKeyColumns("idPerson")
                .executeAndReturnKey(mapInsertParameters(person, salt, hashedPassword))
                .intValue();    }

    @Override
    public Optional<Person> findPersonById(int idPerson) {
        String sql = "SELECT * FROM Person WHERE idPerson = ?";
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(sql, new Object[]{idPerson}, Person.class));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }


    @Override
    public List<Person> findAllPersons() { return null;
        /*String sql = "SELECT * FROM Person";
        return jdbcTemplate.query(sql, );*/
    }

    public void updatePerson(Person person) {
        String sql = "UPDATE Person SET firstName = ?, prefix = ?, surname = ?, email = ?, phoneNumber = ? WHERE idPerson = ?";
        jdbcTemplate.update(sql, person.getFirstname(), person.getPrefix(), person.getSurname(), person.getEmail(), person.getPhoneNumber(), person.getIdPerson());
    }

    public String getSalt(String email) {
        String sql = "SELECT salt FROM Person WHERE email = ?";
        return jdbcTemplate.queryForObject(sql, String.class, email);
    }

    public String getHash(String email) {
        String sql = "SELECT hash FROM Person WHERE email = ?";
        return jdbcTemplate.queryForObject(sql, String.class, email);
    }

    public boolean findEmail(String email) {
        String sql = "Select COUNT(*) from Person where email=?;";
        int count = jdbcTemplate.queryForObject(sql, Integer.class, email);
        return count > 0;
    }

    @Override
    public List<Person> findPersonBySurname(String surname) {
        return null;
    }

    @Override
    public void deletePerson(int idPerson) {
        String sql = "DELETE FROM Person WHERE idPerson = ?";
        jdbcTemplate.update(sql, idPerson);
    }

    private Map<String, Object> mapInsertParameters(Person person, String salt, String hashedPassword) {
        Map<String, Object> insertParameters = new HashMap<>();
        insertParameters.put("firstname", person.getFirstname());
        insertParameters.put("prefix", person.getPrefix());
        insertParameters.put("surname", person.getSurname());
        insertParameters.put("email", person.getEmail());
        insertParameters.put("phoneNumber", person.getPhoneNumber());
        insertParameters.put("salt", salt);
        insertParameters.put("hash", hashedPassword);
        return insertParameters;
    }

    public int getIdPerson(String email) {
        String sql = "SELECT idPerson FROM Person WHERE email = ?";
        return jdbcTemplate.queryForObject(sql, Integer.class, email);
    }
}

