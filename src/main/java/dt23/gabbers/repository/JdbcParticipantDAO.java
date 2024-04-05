package dt23.gabbers.repository;

import dt23.gabbers.model.Participant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
@Repository
public class JdbcParticipantDAO implements ParticipantDAO {
    JdbcTemplate jdbcTemplate;
    List<Participant> participantList = new ArrayList<>();


    @Autowired
    public JdbcParticipantDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void save(Participant participant) {

    }

    @Override
    public Participant findParticipantById(int participantId) {
        return participantList.stream()
                .filter(k -> k.getIdPerson() == participantId)
                .findFirst().get();
    }

    @Override
    public List<Participant> findAllParticipants() {
        String sql = "Select * From Participant";
        return jdbcTemplate.query(sql, new JdbcParticipantDAO.ParticipantRowMapper());
    }

    @Override
    public void update(Participant participant) {

    }

    @Override
    public List<Participant> findParticipantBySurname(String surname) {
        participantList.stream()
                .filter(k -> k.getSurName()
                        .equals(surname))
                .findFirst()
                .get();
        return participantList;
    }

    private class ParticipantRowMapper implements RowMapper<Participant> {
        @Override
        public Participant mapRow(ResultSet resultSet, int rowNumber)
                throws SQLException {
            return new Participant(resultSet.getInt("idPerson"),
                    resultSet.getDate("birthDate"),
                    resultSet.getString("zipCode"),
                    resultSet.getString("ageCategory"));
        }
    }
}
