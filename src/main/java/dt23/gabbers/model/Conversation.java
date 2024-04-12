package dt23.gabbers.model;

import java.time.LocalDateTime;

public class Conversation {
    private int idConversation;
    private Person person;
    private Admin admin;
    private LocalDateTime timeStamp;
    private String message;
    private String response;

    public Conversation(int idConversation, Person person, Admin admin, LocalDateTime timeStamp, String message, String response) {
        this.idConversation = idConversation;
        this.person = person;
        this.admin = admin;
        this.timeStamp = timeStamp;
        this.message = message;
        this.response = response;
    }

    public void assignNewId(int newId) {
        this.idConversation = newId;
    }

    @Override
    public String toString() {
        return "Conversation{" +
                "idConversation=" + idConversation +
                ", person=" + person +
                ", admin=" + admin +
                ", timeStamp=" + timeStamp +
                ", message='" + message + '\'' +
                ", response='" + response + '\'' +
                '}';
    }

    public int getIdConversation() {
        return idConversation;
    }

    public void setIdConversation(int idConversation) {
        this.idConversation = idConversation;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public Admin getAdmin() {
        return admin;
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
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