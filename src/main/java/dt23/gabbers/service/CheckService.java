package dt23.gabbers.service;

import dt23.gabbers.model.Activity;
import dt23.gabbers.model.Bus;
import dt23.gabbers.model.Participant;

public class CheckService {
    private final int MAX_LENGTH = 45;
    public final int MAX_PREFIXLENGTH = 10;

    protected boolean checkPerson(String firstName, String prefix, String surname, String email, String phoneNumber) {
        return (checkFirstName(firstName) && checkPrefix(prefix) && checkSurname(surname) && checkEmail(email) && checkPhoneNumber(phoneNumber));
    }

    boolean checkParticipant(Participant participant) {
        return (checkZipCode(participant.getZipCode()) && checkHouseNumber(participant.getHouseNumber()) && checkAgeCategory(participant.getAgeCategory()));
    }

    protected boolean checkFirstName(String firstName) {
        if (firstName.matches("[A-Z][a-zA-Z]*")) {
            return (firstName.length() <= MAX_LENGTH);
        }
        return false;
    }

    protected boolean checkPrefix(String prefix) {
        if (prefix == null || prefix.length() <= MAX_PREFIXLENGTH) {
            return (prefix == null || prefix.matches("[a-z ]*"));
        }
        return false;
    }

    protected boolean checkSurname(String surname) {
        if (surname.matches("[A-Z][a-zA-Z]*")) {
            return (surname.length() <= MAX_LENGTH);
        }
        return false;
    }

    protected boolean checkEmail(String email) {
        return (email.matches("[a-zA-Z0-9]{3,45}@[a-zA-Z0-9]{3,45}([.][a-zA-Z]{2,5}){1,2}"));
    }

    protected boolean checkPhoneNumber(String phoneNumber) {
        return (phoneNumber.matches("[0]{1}([0-9]{3})?[1-9]{1}[0-9]{8}"));
    }

    protected boolean checkZipCode(String zipCode) {
        return zipCode.matches("[1-9]{1}[0-9]{3} ?[a-zA-Z]{2}");
    }

    protected boolean checkHouseNumber(String houseNumber) {
        return houseNumber.matches("[1-9]\\d*(\\s*[-/]\\s*[1-9]\\d*)?(\\s?[a-zA-Z])?");
    }

    protected boolean checkAgeCategory(String ageCategory) {
        if (!ageCategory.equals("onderbouw")) {
            if (!ageCategory.equals("bovenbouw")) {
                return ageCategory.equals("senioren");
            }
        }
        return false;
    }

    protected boolean checkBus(Bus bus) {
        return (checkNumberPlate(bus.getNumberPlateBus()) && checkCapacity(bus.getCapacity()));
    }

    protected boolean checkNumberPlate(String numberPlate) {
        if (numberPlate.length() == 8) {
            return (numberPlate.matches("(?i)[A-Z0-9]{1,3}-[A-Z0-9]{2,3}-[A-Z0-9]{1,3}"));
        }return false;
    }

    protected boolean checkCapacity(int capacity) {
        return capacity > 0 && capacity <= 8;
    }

    protected boolean checkActivity(Activity activity) {
        return (checkZipCode(activity.getZipCode()) && checkHouseNumber(activity.getHouseNumber()) && checkAgeCategory(activity.getAgeCategory()));
    }
    protected boolean checkMinAmount(int amount){
        return amount >= 4 ;
    }
    protected boolean checkMaxAmount(int amount){
        return amount <= 25 ;
    }

}
