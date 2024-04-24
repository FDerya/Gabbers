package dt23.gabbers.DAO;

import dt23.gabbers.model.Participant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;

@Repository
public class JdbcParticipantDAO implements ParticipantDAO {
    JdbcTemplate jdbcTemplate;
    DataSource dataSource;
    JdbcPersonDAO jdbcPersonDAO;

    @Autowired
    public JdbcParticipantDAO(JdbcTemplate jdbcTemplate, DataSource dataSource, JdbcPersonDAO jdbcPersonDAO) {
        this.jdbcTemplate = jdbcTemplate;
        this.dataSource = dataSource;
        this.jdbcPersonDAO = jdbcPersonDAO;
    }

    @Override
    public void addParticipant(Participant participant) {
        String sql = "INSERT INTO Participant(idPerson, zipCode, houseNumber, ageCategory) VALUES (?,?,?,?);";
        jdbcTemplate.update(sql, participant.getIdPerson(), participant.getZipCode(), participant.getHouseNumber(),
                participant.getAgeCategory());

    }

    @Override
    public List<Participant> findParticipantBySurname(String surname) {
        String sql = "Select * From Gabbers.Participant p join Gabbers.Person pe on p.idPerson = pe.idPerson where surname = ?;";
        return (List<Participant>) jdbcTemplate.query(sql, participantsRowMapper, surname);
    }

    public void deleteParticipant(Participant participant) {
        String sql = "DELETE FROM Participant WHERE idPerson = :idPerson";
        Map<String, Object> paramMap = Collections.singletonMap("idPerson", participant.getIdPerson());
        jdbcTemplate.update(sql, paramMap);
    }

    public List<Participant> getParticipantByActivityId(int activityId) {
        String sql = "Select * from Participant p Join Workshop w on p.idPerson = w.idPerson where idActivity = ?";
        return jdbcTemplate.query(sql, participantsRowMapper, activityId);
    }

    private Map<String, Object> mapInsertParameters(Participant participant) {
        Map<String, Object> insertParameters = new HashMap<>();
        insertParameters.put("idPerson", participant.getIdPerson());
        insertParameters.put("zipCode", participant.getZipCode());
        insertParameters.put("houseNumber", participant.getHouseNumber());
        insertParameters.put("ageCategory", participant.getAgeCategory());
        return insertParameters;
    }

    private final RowMapper<Participant> participantsRowMapper = (rs, rowNum) -> {
        int idPerson = rs.getInt("idPerson") - 1;
        String username = rs.getString("username");
        String password = rs.getString("password");
        String firstName = rs.getString("firstName");
        String prefix = rs.getString("prefix");
        String surname = rs.getString("surname");
        String email = rs.getString("email");
        String phoneNumber = rs.getString("phoneNumber");
        String zipCode = rs.getString("zipCode");
        String houseNumber = rs.getString("houseNumber");
        String ageCategory = rs.getString("ageCategory");
        return new Participant(idPerson, username, password, firstName, prefix, surname, email, phoneNumber, zipCode, houseNumber, ageCategory, null);
    };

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
                    resultSet.getString("ageCategory"), null);


            @Override
            public Optional<Participant> findParticipantById ( int participantId){
                String sql = "Select * from Gabbers.Person p Join Gabbers.Participant pe on p.idPerson = pe.idPerson where p.idPerson = ?;";
                List<Participant> resultList =
                        jdbcTemplate.query(sql, new ParticipantRowMapper(), participantId);
                if (resultList.size() == 0) {
                    return Optional.empty();
                } else {
                    return Optional.of(resultList.get(0));
                }
            }

            @Override
            public List<Participant> findAllParticipants () {
                String sql = "Select * From Gabbers.Participant p join Gabbers.Person pe where p.idPerson = pe.idPerson;";
                return jdbcTemplate.query(sql, participantsRowMapper);
            }

            @Override
            public void updateParticipant (Participant participant){
                String sql =
                        "Insert into Participant(zipCode, houseNumber, ageCategory) values (?,?,?) where idPerson = ?";
                KeyHolder keyHolder = new GeneratedKeyHolder();
                jdbcTemplate.update(connection -> {
                    PreparedStatement ps =
                            connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                    ps.setString(1, participant.getZipCode());
                    ps.setString(1, participant.getHouseNumber());
                    ps.setString(2, participant.getAgeCategory());
                    return ps;
                }, keyHolder);
                int idx = keyHolder.getKey().intValue();
            }

            @Override
            public List<Participant> findParticipantBySurname (String surname){
                String sql = "Select * From Gabbers.Participant p join Gabbers.Person pe on p.idPerson = pe.idPerson where surname = ?;";
                return (List<Participant>) jdbcTemplate.query(sql, participantsRowMapper, surname);
            }
            public void deleteParticipant (Participant participant){
                String sql = "DELETE FROM Participant WHERE idPerson = :idPerson";
                Map<String, Object> paramMap = Collections.singletonMap("idPerson", participant.getIdPerson());
                jdbcTemplate.update(sql, paramMap);
            }
            public List<Participant> getParticipantByActivityId ( int activityId){
                String sql = "Select * from Participant Join workshop on id = idPerson where idActivity = ?";
                return jdbcTemplate.query(sql, participantsRowMapper, activityId);
            }
            private Map<String, Object> mapInsertParameters (Participant participant){
                Map<String, Object> insertParameters = new HashMap<>();
                insertParameters.put("idPerson", participant.getIdPerson());
                insertParameters.put("zipCode", participant.getZipCode());
                insertParameters.put("houseNumber", participant.getHouseNumber());
                insertParameters.put("ageCategory", participant.getAgeCategory());
                return insertParameters;
            }
            private final RowMapper<Participant> participantsRowMapper = (rs, rowNum) -> {
                int idPerson = rs.getInt("idPerson") - 1;
                String username = rs.getString("username");
                String password = rs.getString("password");
                String firstName = rs.getString("firstName");
                String prefix = rs.getString("prefix");
                String surname = rs.getString("surname");
                String email = rs.getString("email");
                String phoneNumber = rs.getString("phoneNumber");
                String zipCode = rs.getString("zipCode");
                String houseNumber = rs.getString("houseNumber");
                String ageCategory = rs.getString("ageCategory");
                return new Participant(idPerson, username, password, firstName, prefix, surname, email, phoneNumber, zipCode, houseNumber, ageCategory, null);
            };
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
                            resultSet.getString("ageCategory"), null);

                }
            }


        }

