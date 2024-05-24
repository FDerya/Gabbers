package dt23.gabbers.service;

import dt23.gabbers.model.Participant;

public class CheckService {
   private final int MAX_LENGTH = 45;
   public final int MAX_PREFIXLENGTH = 10;

   protected boolean checkPerson (String firstName, String prefix, String surname, String email, String phoneNumber) {
       return (checkFirstName(firstName) && checkPrefix(prefix) && checkSurname(surname) && checkEmail(email) && checkPhoneNumber(phoneNumber));
   }
   boolean checkParticipant(Participant participant) {
        return (checkZipCode(participant) && checkHouseNumber(participant) && checkAgeCategory(participant));
    }

    private boolean checkFirstName(String firstName) {
        if (firstName.matches("[A-Z][a-zA-Z]*")) {
            return (firstName.length() <= MAX_LENGTH);
        }
        return false;
    }

    public boolean checkPrefix(String prefix) {
        return (prefix.matches("[a-zA-Z]*"));// {
          //  if(prefix.length() <= MAX_PREFIXLENGTH);
        //}
        //return false;
    }
    protected boolean checkSurname(String surname) {
        if (surname.matches("[A-Z][a-zA-Z]*")) {
            return (surname.length() <= MAX_LENGTH);
        }
        return false;
    }
    protected boolean checkEmail(String email){
        return (email.matches("[a-zA-Z0-9]{3,45}@[a-zA-Z0-9]{3,45}([.][a-zA-Z]{2,5}){1,2}"));
    }
    protected boolean checkPhoneNumber(String phoneNumber){
        return (phoneNumber.matches("[0]{1}([0-9]{3})?[1-9]{1}[0-9]{8}"));
    }
    protected boolean checkZipCode(Participant participant) {
        return participant.getZipCode().matches("[1-9]{1}[0-9]{3}[a-zA-Z]{2}");
    }

    protected boolean checkHouseNumber(Participant participant) {
        return participant.getHouseNumber().matches("[1-9]\\d*(\\s*[-/]\\s*[1-9]\\d*)?(\\s?[a-zA-Z])?");
    }

    protected boolean checkAgeCategory(Participant participant){
        if (!participant.getAgeCategory().equals("onderbouw")){
            if (!participant.getAgeCategory().equals("bovenbouw")){
                return participant.getAgeCategory().equals("senioren");
            }
        }
        return false;
    }
}
