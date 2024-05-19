package dt23.gabbers.repository;

import dt23.gabbers.model.Conversation;

import java.util.List;

public interface ConversationDAO {
    void addConversation(Conversation conversation);

    void updateConversation(Conversation conversation);

    void deleteConversation(int conversationId);

    Conversation getConversationById(int conversationId);

    List<Conversation> getAllConversations();

    List<Conversation> getConversationByIdPerson(int conversationId);
}


