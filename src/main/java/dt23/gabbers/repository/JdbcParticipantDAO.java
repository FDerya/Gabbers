package dt23.gabbers.repository;

import dt23.gabbers.model.Activity;
import dt23.gabbers.model.Participant;
import dt23.gabbers.model.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;


import javax.sql.DataSource;
import java.sql.*;
import java.util.*;
@Repository
public class JdbcParticipantDAO implements ParticipantDAO {
    JdbcTemplate jdbcTemplate;
    DataSource dataSource;

    JdbcPersonDAO jdbcPersonDAO;


    @Autowired
    public JdbcParticipantDAO(JdbcTemplate jdbcTemplate, DataSource dataSource) {
        this.jdbcTemplate = jdbcTemplate;
        this.dataSource = dataSource;
    }

    @Override
    public void addParticipant(Participant participant) {
        SimpleJdbcInsert simpleJdbcInsert = new SimpleJdbcInsert(dataSource);
        simpleJdbcInsert.withTableName("Participant").usingGeneratedKeyColumns("idPerson");
    }

    @Override
    public Optional<Participant> findParticipantById(int participantId) {
        String sql = "Select * from participant where idPerson = ?;";
        List<Participant> resultList =
                jdbcTemplate.query(sql, new ParticipantRowMapper(), participantId);
        if (resultList.size() == 0) {
            return Optional.empty();
        } else {
            return Optional.of(resultList.get(0));
        }
    }

    @Override
    public List<Participant> findAllParticipants() {
        String sql = "Select * From Participant";
        return jdbcTemplate.query(sql, new ParticipantRowMapper());
    }

    @Override
    public void updateParticipant(Participant participant) {
        String sql =
                "Insert into participant(zipCode, houseNumber, ageCategory) values (?,?,?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(new PreparedStatementCreator() {
            @Override
            public PreparedStatement createPreparedStatement(Connection connection)
                    throws SQLException {
                PreparedStatement ps =
                        connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, participant.getZipCode());
                ps.setString(1, participant.getHouseNumber());
                ps.setString(2, participant.getAgeCategory());
                return ps;
            }
        }, keyHolder);
        int id = keyHolder.getKey().intValue();
    }

    @Override
    public List<Participant> findParticipantBySurname(String surname) {
        String sql = "Select * From Participant";
        return (List<Participant>) jdbcTemplate.query(sql, new ParticipantRowMapper()).stream().filter(participant -> Boolean.parseBoolean((surname)));
    }
    public void deleteParticipant(Participant participant){
        String sql = "DELETE FROM participant WHERE idPerson = :idPerson";
        Map<String, Object> paramMap = Collections.singletonMap("idPerson", Person.getIdPerson());
        jdbcTemplate.update(sql, paramMap);
    }
public List<Participant> getParticipantByActivityId(int activityId){
        String sql = "Select * from Participant Join workshop on id = idPerson where idActivity = ?";
        return jdbcTemplate.query(sql, new ParticipantRowMapper(), activityId);
}
    private Map<String, Object> mapInsertParameters(Participant participant) {
        Map<String, Object> insertParameters = new HashMap<>();
        insertParameters.put("zipCode", participant.getZipCode());
        insertParameters.put("houseNumber", participant.getHouseNumber());
        insertParameters.put("ageCategory", participant.getAgeCategory());
    return insertParameters;
    }

private class ParticipantRowMapper implements RowMapper<Participant> {
    @Override
    public Participant mapRow(ResultSet resultSet, int rowNumber)
            throws SQLException {
        return new Participant(resultSet.getInt("idPerson"),
                resultSet.getString("username"),
                resultSet.getString("password"),
                resultSet.getString("firstName"),
                resultSet.getString("prefix"),
                resultSet.getString("surname"),
                resultSet.getString("email"),
                resultSet.getString("phoneNumber"),
                resultSet.getString("zipCode"),
                resultSet.getString("houseNumber"),
                resultSet.getString("ageCategory"),
                (List<Activity>) resultSet.getArray("activity"));
    }
}
}
