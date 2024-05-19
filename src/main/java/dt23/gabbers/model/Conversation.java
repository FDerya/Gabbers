package dt23.gabbers.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public class Conversation {
    @JsonProperty("idConversation")
    private int idConversation;

    @JsonProperty("idPerson")
    private int idPerson;

    @JsonProperty("idAdmin")
    private int idAdmin;

    @JsonProperty("timeStamp")
    private LocalDateTime timeStamp;

    @JsonProperty("message")
    private String message;

    @JsonProperty("response")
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

    public Conversation(){

    }

    @Override
    public String toString() {
        return "Conversation{" +
                "idConversation=" + idConversation +
                ", idPerson=" + idPerson +
                ", idAdmin=" + idAdmin +
                ", timeStamp=" + timeStamp +
                ", message='" + message + '\'' +
                ", response='" + response + '\'' +
                '}';
    }

    // Getters en Setters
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