package dt23.gabbers.DAO;

import dt23.gabbers.model.Conversation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

@Repository
@Transactional
public class JdbcConversationDAO implements ConversationDAO {
    private JdbcTemplate jdbcTemplate;
    private JdbcPersonDAO jdbcPersonDAO;
    private JdbcAdminDAO jdbcAdminDAO;

    @Autowired
    public JdbcConversationDAO(JdbcTemplate jdbcTemplate, JdbcPersonDAO jdbcPersonDAO, JdbcAdminDAO jdbcAdminDAO) {
        this.jdbcTemplate = jdbcTemplate;
        this.jdbcPersonDAO = jdbcPersonDAO;
        this.jdbcAdminDAO = jdbcAdminDAO;
    }

    @Override
    @Transactional
    public void addConversation(Conversation conversation) {
                String sql = "INSERT INTO Conversation (idConversation, idPerson, idAdmin, timeStamp, message, response) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, conversation.getIdConversation(), conversation.getIdPerson(),
                conversation.getIdAdmin(),
                conversation.getTimeStamp(), conversation.getMessage(), conversation.getResponse());
    }

    @Override
    public Conversation getConversationById(int idConversation) {
        String sql = "SELECT * FROM Conversation WHERE idConversation = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{idConversation}, new ConversationRowMapper(jdbcPersonDAO, jdbcAdminDAO));
    }
    @Override
    public List<Conversation> getConversationByIdPerson(int idPerson) {
        String sql = "SELECT * FROM Conversation WHERE idPerson = ?";
        return jdbcTemplate.query(sql, new Object[]{idPerson}, new ConversationRowMapper(jdbcPersonDAO, jdbcAdminDAO));
    }

    @Override
    public List<Conversation> getConversationByIdAdmin(int idAdmin) {
        String sql = "SELECT * FROM Conversation WHERE idAdmin = ?";
        return jdbcTemplate.query(sql, new Object[]{idAdmin}, new ConversationRowMapper(jdbcPersonDAO, jdbcAdminDAO));
    }

    @Override
    @Transactional
    public void updateConversation(Conversation conversation) {
        String sql = "UPDATE Conversation SET idPerson = ?, idAdmin = ?, timeStamp = ?, " +
                "message = ?, response = ? WHERE idConversation = ?";
        jdbcTemplate.update(sql, conversation.getIdPerson(), conversation.getIdAdmin(),
                conversation.getTimeStamp(), conversation.getMessage(), conversation.getResponse(), conversation.getIdConversation());
    }

    @Override
    @Transactional
    public void deleteConversation(int conversationId) {
        String sql = "DELETE FROM Conversation WHERE idConversation = ?";
        jdbcTemplate.update(sql, conversationId);
    }

    @Override
    public List<Conversation> getAllConversations() {
        String sql = "SELECT * FROM Conversation";
        return jdbcTemplate.query(sql, new ConversationRowMapper(jdbcPersonDAO, jdbcAdminDAO));
    }

    @Component
    class ConversationRowMapper implements RowMapper<Conversation> {
        private JdbcPersonDAO jdbcPersonDAO;
        private JdbcAdminDAO jdbcAdminDAO;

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

            return new Conversation(idConversation, idPerson, idAdmin, timeStamp, message, response);
        }
    }
}




