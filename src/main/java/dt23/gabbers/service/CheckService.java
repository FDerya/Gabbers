package dt23.gabbers.service;

import dt23.gabbers.model.Participant;

public class CheckService {
   private final int MAX_LENGTH = 45;

   protected boolean checkPerson (String username, String firstName, String prefix, String surname, String email, String phoneNumber) {
       return (checkUsername(username) && checkFirstName(firstName) && checkPrefix(prefix) && checkSurname(surname) && checkEmail(email) && checkPhoneNumber(phoneNumber));
   }
   boolean checkParticipant(Participant participant) {
        return (checkZipCode(participant) && checkHouseNumber(participant) && checkAgeCategory(participant));
    }
    protected boolean checkUsername(String username) {
        return (username.matches("[a-zA-Z]{45}"));
    }



    private boolean checkFirstName(String firstName) {
        if (firstName.matches("[a-zA-Z]*")) {
            return (firstName.length() <= MAX_LENGTH);
        }
        return false;
    }

    protected boolean checkPrefix(String prefix) {
        if (prefix.matches("[a-zA-Z]*")) {
            return (prefix.length() <= 10);
        }
        return false;
    }
    protected boolean checkSurname(String surname) {
        if (surname.matches("[a-zA-Z]*")) {
            return (surname.length() <= MAX_LENGTH);
        }
        return false;
    }
    protected boolean checkEmail(String email){
        return (email.matches("^(?=.{1,64}@)[A-Za-z0-9_-]+(\\\\.[A-Za-z0-9_-]+)*@[^-][A-Za-z0-9-]+(\\\\.[A-Za-z0-9-]+)*(\\\\.[A-Za-z]{2,})$"));
    }
    protected boolean checkPhoneNumber(String phoneNumber){
        return (phoneNumber.matches("[0]\\d{9}"+"|^(\\\\+\\\\d{1,3}\\d{9})"));
    }
    protected boolean checkZipCode(Participant participant) {
        return participant.getZipCode().matches("[1-9]{1}[0-9]{3}[a-zA-Z]{2}");
    }

    protected boolean checkHouseNumber(Participant participant) {
        return participant.getHouseNumber().matches("[1-9]\\d*(\\s*[-/]\\s*[1-9]\\d*)?(\\s?[a-zA-Z])?");
    }

    protected boolean checkAgeCategory(Participant participant){
        if (participant.getAgeCategory().equals("onderbouw")){
            if (participant.getAgeCategory().equals("bovenbouw")){
                return participant.getAgeCategory().equals("senioren");
            }
        }
        return false;
    }
}
