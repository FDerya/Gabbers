package dt23.gabbers.model;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
public class Participant extends Person {
    private String zipCode;
    private String houseNumber;
    private String ageCategory;
    public List<Activity> activityList = new ArrayList<>();

    public Participant(int idPerson, String username, String hash, String firstName, String prefix, String surname, String email, String phoneNumber, String zipCode, String houseNumber, String ageCategory, List<Activity> activityList) {
        super(idPerson, username, hash, firstName, prefix, surname, email, phoneNumber);
        this.zipCode = zipCode;
        this.houseNumber = houseNumber;
        this.ageCategory = ageCategory;
        this.activityList = activityList;
    }

    public Participant() {
    }

    public Participant(String username, String firstName, String prefix, String surname, String email, String phoneNumber) {
    }


    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getAgeCategory() {
        return ageCategory;
    }

    public void setAgeCategory(String ageCategory) {
        this.ageCategory = ageCategory;
    }

    public String getHouseNumber() {
        return houseNumber;
    }

    public void setHouseNumber(String houseNumber) {
        this.houseNumber = houseNumber;
    }


    public List<Activity> getActivityList() {
        return activityList;
    }

    public void setActivityList(List<Activity> activityList) {
        this.activityList = activityList;
    }

}
