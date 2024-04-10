package dt23.gabbers.service;

import dt23.gabbers.model.Conversation;
import dt23.gabbers.repository.ConversationDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConversationService {
    private final ConversationDAO conversationDAO;

    public ConversationService(ConversationDAO conversationDAO) {
        this.conversationDAO = conversationDAO;
    }

    public void addConversation(Conversation conversation) {
        conversationDAO.addConversation(conversation);
    }

    public void updateConversation(Conversation conversation) {
        conversationDAO.updateConversation(conversation);
    }

    public Conversation getConversationById(int idConversation) {
        return conversationDAO.getConversationById(idConversation);
    }

    public List<Conversation> getAllConversations() {
        return conversationDAO.getAllConversations();
    }

    public List<Conversation> getConversationByIdPerson(int idPerson) {
        return conversationDAO.getConversationByIdPerson(idPerson);
    }

    public void deleteConversation(int idConversation) {
        conversationDAO.deleteConversation(idConversation);
    }
}