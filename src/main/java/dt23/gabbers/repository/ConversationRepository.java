package dt23.gabbers.repository;

import dt23.gabbers.DAO.JdbcConversationDAO;
import dt23.gabbers.model.Conversation;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ConversationRepository {
    private JdbcConversationDAO jdbcConversationDAO;

    public ConversationRepository(JdbcConversationDAO jdbcConversationDAO) {
        this.jdbcConversationDAO = jdbcConversationDAO;
    }

    public void addConversation(Conversation conversation) {
        jdbcConversationDAO.addConversation(conversation);
    }

    public List<Conversation> getConversationByIdPerson(int idPerson) {
        return jdbcConversationDAO.getConversationByIdPerson(idPerson);
    }

    public List<Conversation> getAllConversations() {
        return jdbcConversationDAO.getAllConversations();
    }

    public void updateConversation(Conversation conversation) {
        jdbcConversationDAO.updateConversation(conversation);
    }

    public void deleteConversation(int idConversation) {
        jdbcConversationDAO.deleteConversation(idConversation);
    }

    public List<Conversation> getConversationByIdAdmin(int idAdmin) {
        return jdbcConversationDAO.getConversationByIdAdmin(idAdmin);
    }

    public Conversation getConversationById(int idConversation) {
        return jdbcConversationDAO.getConversationById(idConversation);
    }
}