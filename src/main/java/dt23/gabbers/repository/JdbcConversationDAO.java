package dt23.gabbers.repository;

import dt23.gabbers.model.Admin;
import dt23.gabbers.model.Conversation;
import dt23.gabbers.model.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcConversationDAO implements ConversationDAO {
    private final JdbcTemplate jdbcTemplate;
    private final JdbcPersonDAO jdbcPersonDAO;
    private final JdbcAdminDAO jdbcAdminDAO;

    @Autowired
    public JdbcConversationDAO(JdbcTemplate jdbcTemplate, JdbcPersonDAO jdbcPersonDAO, JdbcAdminDAO jdbcAdminDAO) {
        this.jdbcTemplate = jdbcTemplate;
        this.jdbcPersonDAO = jdbcPersonDAO;
        this.jdbcAdminDAO = jdbcAdminDAO;
    }

    @Override
    public void addConversation(Conversation conversation) {
        int newId = generateUniqueId();
        conversation.assignNewId(newId);

        String sql = "INSERT INTO Conversation (idConversation, idPerson, idAdmin, timeStamp, message, response) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, conversation.getIdConversation(), Person.getIdPerson(), conversation.getAdmin().getIdAdmin(),
                conversation.getTimeStamp(), conversation.getMessage(), conversation.getResponse());
    }

    private int generateUniqueId() {
        String sql = "SELECT MAX(idConversation) FROM Conversation";
        Integer maxId = jdbcTemplate.queryForObject(sql, Integer.class);
        return (maxId != null) ? maxId + 1 : 1;
    }

    @Override
    public void updateConversation(Conversation conversation) {
        String sql = "UPDATE Conversation SET idPerson = ?, idAdmin = ?, timeStamp = ?, " +
                "message = ?, response = ? WHERE idConversation = ?";
        jdbcTemplate.update(sql, Person.getIdPerson(), conversation.getAdmin().getIdAdmin(),
                conversation.getTimeStamp(), conversation.getMessage(), conversation.getResponse(), conversation.getIdConversation());
    }

    @Override
    public void deleteConversation(int conversationId) {
        String sql = "DELETE FROM Conversation WHERE idConversation = ?";
        jdbcTemplate.update(sql, conversationId);
    }

    @Override
    public Conversation getConversationById(int conversationId) {
        String sql = "SELECT * FROM Conversation WHERE idConversation = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{conversationId}, new ConversationRowMapper(jdbcPersonDAO, jdbcAdminDAO));
    }

    @Override
    public List<Conversation> getAllConversations() {
        String sql = "SELECT * FROM Conversation";
        return jdbcTemplate.query(sql, new ConversationRowMapper(jdbcPersonDAO, jdbcAdminDAO));
    }

    @Override
    public List<Conversation> getConversationByIdPerson(int idPerson) {
        String sql = "SELECT * FROM Conversation WHERE idPerson = ?";
        return jdbcTemplate.query(sql, new Object[]{idPerson}, new ConversationRowMapper(jdbcPersonDAO, jdbcAdminDAO));
    }
}

@Component
class ConversationRowMapper implements RowMapper<Conversation> {
    private final JdbcPersonDAO jdbcPersonDAO;
    private final JdbcAdminDAO jdbcAdminDAO;

    @Autowired
    public ConversationRowMapper(JdbcPersonDAO jdbcPersonDAO, JdbcAdminDAO jdbcAdminDAO) {
        this.jdbcPersonDAO = jdbcPersonDAO;
        this.jdbcAdminDAO = jdbcAdminDAO;
    }

    @Override
    public Conversation mapRow(ResultSet rs, int rowNum) throws SQLException {
        int idConversation = rs.getInt("idConversation");
        int idPerson = rs.getInt("idPerson");
        int idAdmin = rs.getInt("idAdmin");
        LocalDateTime timeStamp = rs.getTimestamp("timeStamp").toLocalDateTime();
        String message = rs.getString("message");
        String response = rs.getString("response");

        Optional<Person> personOptional = jdbcPersonDAO.findPersonById(idPerson);
        Person person = personOptional.orElse(null);

        Admin admin = jdbcAdminDAO.findAdminById(idAdmin);

        return new Conversation(idConversation, person, admin, timeStamp, message, response);
    }
}


