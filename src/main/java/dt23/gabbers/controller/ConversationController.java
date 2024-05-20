package dt23.gabbers.controller;

import dt23.gabbers.model.Conversation;
import dt23.gabbers.service.AdminService;
import dt23.gabbers.service.ConversationService;
import dt23.gabbers.service.PersonService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
    private static final Logger logger = LoggerFactory.getLogger(ConversationController.class);
    private final AdminService adminService;
    private final PersonService personService;
    private final ConversationService conversationService;

    @Autowired
    public ConversationController(AdminService adminService, PersonService personService,
                                  ConversationService conversationService) {
        this.adminService = adminService;
        this.personService = personService;
        this.conversationService = conversationService;
    }

    // Create
    @PostMapping("/nieuw")
    public ResponseEntity<?> addConversation(@RequestBody Conversation conversation) {
        try {
            conversationService.addConversation(conversation);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (Exception e) {
            logger.error("Er is een fout opgetreden tijdens het opslaan van het gesprek", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Read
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
            logger.error("Failed to retrieve conversations", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/admin/{idAdmin}")
    public ResponseEntity<List<Conversation>> getConversationByIdAdmin(@PathVariable int idAdmin) {
        try {
            List<Conversation> conversations = conversationService.getConversationByIdAdmin(idAdmin);
            return ResponseEntity.ok(conversations);
        } catch (Exception e) {
            logger.error("Failed to retrieve conversations for admin id: " + idAdmin, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/persoon/{idPersoon}")
    public ResponseEntity<List<Conversation>> getConversationByIdPerson(@PathVariable int idPersoon) {
        try {
            List<Conversation> conversations = conversationService.getConversationByIdPerson(idPersoon);
            return ResponseEntity.ok(conversations);
        } catch (Exception e) {
            logger.error("Failed to retrieve conversations for person id: " + idPersoon, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Update
    @PutMapping("/bijwerken/{idGesprek}")
    public ResponseEntity<?> updateConversation(@PathVariable int idGesprek,
                                                @RequestBody Conversation conversation) {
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

    // Delete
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

    static class ConversationNotFoundException extends RuntimeException {
        public ConversationNotFoundException(String message) {
            super(message);
        }
    }
}
