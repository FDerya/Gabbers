package dt23.gabbers.DAO;

import dt23.gabbers.model.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import javax.xml.crypto.Data;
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
    public Optional<Person> findPersonById(int participantId) {
            return null;
    }

    @Override
    public List<Person> findAllPersons() {
        return null;
    }

    public void updatePerson(Person person) {
        String sql = "UPDATE Person SET username = ?, firstName = ?, prefix = ?, surname = ?, email = ?, phoneNumber = ? WHERE idPerson = ?";
        jdbcTemplate.update(sql, person.getUsername(), person.getFirstName(), person.getPrefix(), person.getSurname(), person.getEmail(), person.getPhoneNumber(), person.getIdPerson());
    }

    public String getSalt(String username) {
        String sql = "SELECT salt FROM Person WHERE username = ?";
        return jdbcTemplate.query(sql, new Object[]{username}, rs -> {
            if (rs.next()) {
                return rs.getString("salt").trim();
            } else {
                return null;
            }
        });
    }

    public String getHash(String username) {
        String sql = "SELECT hash FROM Person WHERE username = ?";
        return jdbcTemplate.query(sql, new Object[]{username}, rs -> {
            if (rs.next()) {
                return rs.getString("hash").trim();
            } else {
                return null;
            }
        });
    }

    public boolean findUsername(String username) {
        String sql = "Select COUNT(*) from Person where username=?;";
        int count = jdbcTemplate.queryForObject(sql, Integer.class, username);
        return count > 0;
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
    private Map<String, Object> mapInsertParameters(String username, String password, String firstName, String prefix, String surname, String email, String phoneNumber) {
        Map<String, Object> insertParameters = new HashMap<>();
        insertParameters.put("username", username);
        insertParameters.put("password", password);
        insertParameters.put("firstName", firstName);
        insertParameters.put("prefix", prefix);
        insertParameters.put("surname", surname);
        insertParameters.put("email", email);
        insertParameters.put("phoneNumber", phoneNumber);
        return insertParameters;
    }
    private Map<String, Object> mapInsertParameters(Person person) {
        Map<String, Object> insertParameters = new HashMap<>();
        insertParameters.put("username", person.getUsername());
        insertParameters.put("hash", person.getHash());
        insertParameters.put("salt", person.getSalt());
        insertParameters.put("firstName", person.getFirstName());
        insertParameters.put("prefix", person.getPrefix());
        insertParameters.put("surname", person.getSurname());
        insertParameters.put("email", person.getEmail());
        insertParameters.put("phoneNumber", person.getPhoneNumber());
        return insertParameters;
    }

    public int addPerson(Person person) {
        SimpleJdbcInsert simpleJdbcInsert = new SimpleJdbcInsert(dataSource);
        try {
            return simpleJdbcInsert.withTableName("Person")
                    .usingGeneratedKeyColumns("idPerson")
                    .executeAndReturnKey(mapInsertParameters(person)).intValue();
        } catch (DataAccessException e) {
            throw new RuntimeException("Fout bij het toevoegen van een persoon: " + e.getMessage());
        }
    }
}
