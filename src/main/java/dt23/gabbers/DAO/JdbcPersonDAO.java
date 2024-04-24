package dt23.gabbers.DAO;

import dt23.gabbers.model.Person;
import dt23.gabbers.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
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
    public int addPerson(String userName, String firstName, String prefix, String surname, String email, String phoneNumber) {
        SimpleJdbcInsert simpleJdbcInsert = new SimpleJdbcInsert(dataSource);
        return simpleJdbcInsert.withTableName("Person").usingGeneratedKeyColumns("idPerson").executeAndReturnKey(mapInsertParameters(userName, null, firstName, prefix, surname, email, phoneNumber)).intValue();
    }

    @Override
    public Optional<Person> findPersonById(int idPerson) { return null; }


    @Override
    public List<Person> findAllPersons() {
        return null;
    }

    @Override
    public void updatePerson(int id, String userName, String firstName, String prefix, String surname, String email, String phoneNumber) {
        String sql = "UPDATE Person SET userName = ?, firstName = ?, prefix = ?, surname = ?, email = ?, phoneNumber = ? WHERE idPerson = ?";
        jdbcTemplate.update(sql, userName, firstName, prefix, surname, email, phoneNumber, id);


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
    private Map<String, Object> mapInsertParameters(String userName, String password, String firstName, String prefix, String surname, String email, String phoneNumber) {
        Map<String, Object> insertParameters = new HashMap<>();
        insertParameters.put("username", userName);
        insertParameters.put("password", password);
        insertParameters.put("firstName", firstName);
        insertParameters.put("prefix", prefix);
        insertParameters.put("surname", surname);
        insertParameters.put("email", email);
        insertParameters.put("phoneNumber", phoneNumber);
        return insertParameters;
    }
}

