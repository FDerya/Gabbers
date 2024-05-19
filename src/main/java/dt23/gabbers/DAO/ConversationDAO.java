package dt23.gabbers.DAO;

import dt23.gabbers.model.Conversation;

import java.util.List;

public interface ConversationDAO {
    void addConversation(Conversation conversation);
    Conversation getConversationById(int conversationId);
    List<Conversation> getConversationByIdPerson(int conversationId);
    List<Conversation> getConversationByIdAdmin(int idAdmin);
    void updateConversation(Conversation conversation);
    void deleteConversation(int conversationId);
    List<Conversation> getAllConversations();
}
