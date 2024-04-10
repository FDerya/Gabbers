package dt23.gabbers.controller;

import dt23.gabbers.model.Conversation;
import dt23.gabbers.service.ConversationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/gesprek")
public class ConversationController {

    private final ConversationService conversationService;

    @Autowired
    public ConversationController(ConversationService conversationService) {
        this.conversationService = conversationService;
    }

    @PostMapping("/creëren")
    public void addConversation(@RequestBody Conversation conversation) {
        conversationService.addConversation(conversation);
    }

    @PutMapping("/bijwerken/{idGesprek}")
    public void updateConversation(@PathVariable int idGesprek, @RequestBody Conversation conversation) {
        conversation.setIdConversation(idGesprek);
        conversationService.updateConversation(conversation);
    }

    @GetMapping("/{idGesprek}")
    public Optional<Conversation> getConversationById(@PathVariable int idGesprek) {
        return Optional.ofNullable(conversationService.getConversationById(idGesprek));
    }

    @GetMapping("/allemaal")
    public List<Conversation> getAllConversations() {
        return conversationService.getAllConversations();
    }

    @GetMapping("/persoon/{idPersoon}")
    public List<Conversation> getConversationByIdPerson(@PathVariable int idPersoon) {
        return conversationService.getConversationByIdPerson(idPersoon);
    }

    @DeleteMapping("/verwijderen/{idGesprek}")
    public void deleteConversation(@PathVariable int idGesprek) {
        conversationService.deleteConversation(idGesprek);
    }
}
