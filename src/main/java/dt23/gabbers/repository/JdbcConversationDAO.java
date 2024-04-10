package dt23.gabbers.repository;

import dt23.gabbers.model.Conversation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class JdbcConversationDAO implements ConversationDAO {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public JdbcConversationDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void addConversation(Conversation conversation) {
        String sql = "INSERT INTO gabbers.conversation (idPerson, idAdmin, timeStamp, message, response) " +
                "VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, conversation.getIdPerson(), conversation.getIdAdmin(),
                conversation.getTimeStamp(), conversation.getMessage(),
                conversation.getResponse());
    }

    @Override
    public void updateConversation(Conversation conversation) {
        String sql = "UPDATE gabbers.conversation SET idPerson = ?, idAdmin = ?, timeStamp = ?, " +
                "message = ?, response = ? WHERE idConversation = ?";
        jdbcTemplate.update(sql, conversation.getIdPerson(), conversation.getIdAdmin(),
                conversation.getTimeStamp(), conversation.getMessage(),
                conversation.getResponse(), conversation.getIdConversation());
    }

    @Override
    public void deleteConversation(int conversationId) {
        String sql = "DELETE FROM gabbers.conversation WHERE idConversation = ?";
        jdbcTemplate.update(sql, conversationId);
    }

    @Override
    public Conversation getConversationById(int conversationId) {
        String sql = "SELECT * FROM gabbers.conversation WHERE idConversation = ?";
        return jdbcTemplate.queryForObject(sql, conversationRowMapper, conversationId);
    }

    @Override
    public List<Conversation> getAllConversations() {
        String sql = "SELECT * FROM gabbers.conversation";
        return jdbcTemplate.query(sql, conversationRowMapper);
    }

    @Override
    public List<Conversation> getConversationByIdPerson(int idPerson) {
        String sql = "SELECT * FROM gabbers.conversation WHERE idPerson = ?";
        return jdbcTemplate.query(sql, conversationRowMapper, idPerson);
    }

    private final RowMapper<Conversation> conversationRowMapper = (rs, rowNum) -> {
        int idConversation = rs.getInt("idConversation");
        int idPerson = rs.getInt("idPerson");
        int idAdmin = rs.getInt("idAdmin");
        LocalDateTime timeStamp = rs.getTimestamp("timeStamp").toLocalDateTime();
        String message = rs.getString("message");
        String response = rs.getString("response");

        return new Conversation(idConversation, idPerson, idAdmin, timeStamp, message, response);
    };
}