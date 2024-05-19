package dt23.gabbers.service;

import dt23.gabbers.model.Conversation;
import dt23.gabbers.repository.ConversationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class ConversationServiceTest {

    @Mock
    private ConversationRepository conversationRepository;

    @InjectMocks
    private ConversationService conversationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void testAddConversation() {
        Conversation conversation = new Conversation();
        conversationService.addConversation(conversation);
        verify(conversationRepository, times(1)).addConversation(conversation);
    }

    @Test
    void testUpdateConversation_existingConversation() {
        Conversation existingConversation = new Conversation();
        existingConversation.setIdConversation(1);
        existingConversation.setMessage("Existing message");
        existingConversation.setResponse("Existing response");

        Conversation updatedConversation = new Conversation();
        updatedConversation.setIdConversation(1);
        updatedConversation.setMessage("New message");
        updatedConversation.setResponse("New response");

        when(conversationRepository.getConversationById(1)).thenReturn(existingConversation);

        conversationService.updateConversation(updatedConversation);

        assertEquals("Existing message\n- " + LocalDateTime.now() + ": New message", existingConversation.getMessage());
        assertEquals("Existing response\n- " + LocalDateTime.now() + ": New response", existingConversation.getResponse());
        verify(conversationRepository, times(1)).updateConversation(existingConversation);
    }

    @Test
    void testUpdateConversation_newConversation() {
        Conversation newConversation = new Conversation();
        newConversation.setIdConversation(1);
        newConversation.setMessage("New message");
        newConversation.setResponse("New response");

        when(conversationRepository.getConversationById(1)).thenReturn(null);

        conversationService.updateConversation(newConversation);

        verify(conversationRepository, times(1)).addConversation(newConversation);
    }

    @Test
    void testGetConversationById() {
        Conversation conversation = new Conversation();
        conversation.setIdConversation(1);
        conversation.setMessage("Test message");
        conversation.setResponse("Test response");

        when(conversationRepository.getConversationById(1)).thenReturn(conversation);

        Conversation retrievedConversation = conversationService.getConversationById(1);

        assertEquals(conversation, retrievedConversation);
    }

    @Test
    void addConversation() {
    }

    @Test
    void updateConversation() {
    }

    @Test
    void getConversationById() {
    }

    @Test
    void getConversationByIdAdmin() {
    }

    @Test
    void getConversationByIdPerson() {
    }

    @Test
    void deleteConversation() {
    }

    @Test
    void getAllConversations() {
    }
}