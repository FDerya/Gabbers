package dt23.gabbers.controller;

import dt23.gabbers.model.Conversation;
import dt23.gabbers.service.ConversationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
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

    @PostMapping("/toevoegen")
    public ResponseEntity<?> addConversation(@RequestBody Conversation conversation) {
        try {
            conversationService.addConversation(conversation);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/bijwerken/{idGesprek}")
    public ResponseEntity<?> updateConversation(@PathVariable int idGesprek, @RequestBody Conversation conversation) {
        try {
            conversation.setIdConversation(idGesprek);
            conversationService.updateConversation(conversation);
            return ResponseEntity.noContent().build();
        } catch (ConversationNotFoundException e) {
            URI uri = URI.create(String.format("http://localhost:8080/gesprek/%d", idGesprek));
            return ResponseEntity.created(uri).body(conversation);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{idGesprek}")
    public ResponseEntity<Conversation> getConversationById(@PathVariable int idGesprek) {
        try {
            Conversation conversation = conversationService.getConversationById(idGesprek);
            return ResponseEntity.of(Optional.ofNullable(conversation));
        } catch (ConversationNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/allemaal")
    public ResponseEntity<List<Conversation>> getAllConversations() {
        try {
            List<Conversation> conversations = conversationService.getAllConversations();
            return ResponseEntity.ok(conversations);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/persoon/{idPersoon}")
    public ResponseEntity<List<Conversation>> getConversationByIdPerson(@PathVariable int idPersoon) {
        try {
            List<Conversation> conversations = conversationService.getConversationByIdPerson(idPersoon);
            return ResponseEntity.ok(conversations);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/verwijderen/{idGesprek}")
    public ResponseEntity<?> deleteConversation(@PathVariable int idGesprek) {
        try {
            conversationService.deleteConversation(idGesprek);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (ConversationNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}

class ConversationNotFoundException extends RuntimeException {
    public ConversationNotFoundException(String message) {
        super(message);
    }
}


