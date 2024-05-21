package dt23.gabbers.service;

import dt23.gabbers.model.Conversation;
import dt23.gabbers.repository.ConversationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ConversationService {
    private final ConversationRepository conversationRepository;

    @Autowired
    public ConversationService(ConversationRepository conversationRepository) {
        this.conversationRepository = conversationRepository;
    }
    public void addConversation(Conversation conversation) {
        conversationRepository.addConversation(conversation);
    }

    public void updateConversation(Conversation conversation) {
        Conversation existingConversation = conversationRepository.getConversationById(conversation.getIdConversation());
        if (existingConversation != null) {

            // Add new message to existing conversation
            String existingMessages = existingConversation.getMessage();
            String newMessage = conversation.getMessage();
            String newMessageWithTimestamp = "- " + LocalDateTime.now() + ": " + newMessage;
            existingConversation.setMessage(existingMessages + "\n" + newMessageWithTimestamp);

            // Add new response to existing conversation
            String existingResponse = existingConversation.getResponse();
            String newResponse = conversation.getResponse();
            String newResponseWithTimestamp = "- " + LocalDateTime.now() + ": " + newResponse;
            existingConversation.setResponse(existingResponse + "\n" + newResponseWithTimestamp);

            // Update conversation
            conversationRepository.updateConversation(existingConversation);
        } else {
            conversationRepository.addConversation(conversation);
        }
    }

    public Conversation getConversationById(int idConversation) {
        return conversationRepository.getConversationById(idConversation);
    }
    public List<Conversation> getConversationByIdAdmin(int idAdmin) {
        return conversationRepository.getConversationByIdAdmin(idAdmin);
    }

    public List<Conversation> getConversationByIdPerson(int idPerson) {
        return conversationRepository.getConversationByIdPerson(idPerson);
    }

    public void deleteConversation(int idConversation) {
        conversationRepository.deleteConversation(idConversation);
    }

    public List<Conversation> getAllConversations() {
        return conversationRepository.getAllConversations();
    }
}

