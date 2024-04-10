package dt23.gabbers.model;

import java.time.LocalDateTime;

public class Conversation {
    private int idConversation;
    private int idPerson;
    private int idAdmin;
    private LocalDateTime timeStamp;
    private String message;
    private String response;

    public Conversation(int idConversation, int idPerson, int idAdmin, LocalDateTime timeStamp,
                        String message, String response) {
        this.idConversation = idConversation;
        this.idPerson = idPerson;
        this.idAdmin = idAdmin;
        this.timeStamp = timeStamp;
        this.message = message;
        this.response = response;
    }

    public int getIdConversation() {
        return idConversation;
    }

    public void setIdConversation(int idConversation) {
        this.idConversation = idConversation;
    }

    public int getIdPerson() {
        return idPerson;
    }

    public void setIdPerson(int idPerson) {
        this.idPerson = idPerson;
    }

    public int getIdAdmin() {
        return idAdmin;
    }

    public void setIdAdmin(int idAdmin) {
        this.idAdmin = idAdmin;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }
}