package dt23.gabbers.model;

import java.util.ArrayList;
import java.util.List;

public class Participant extends Person {
    private String zipCode;
    private String houseNumber;
    private String ageCategory;
    private int idPerson;

    public Participant(int idPerson, String zipCode,String houseNumber, String ageCategory, List<Activity> activityList) {
        super.getUserName();
        super.getPassword();
        super.getFirstName();
        super.getPrefix();
        super.getSurName();
        super.getEmail();
        super.getPhoneNumber();
        this.idPerson = Person.getIdPerson();
        this.zipCode = zipCode;
        this.houseNumber = houseNumber;
        this.ageCategory = ageCategory;
        this.activityList = activityList;
    }

    public Participant() {
        this(0, null, null, null, null);
    }

    public List<Activity> activityList = new ArrayList<>();

    public void addActivityToParticipant(Activity activity){
        activityList.add(activity);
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

    @Override
    public void setIdPerson(int idPerson) {
        this.idPerson = idPerson;
    }

    public List<Activity> getActivityList() {
        return activityList;
    }

    public void setActivityList(List<Activity> activityList) {
        this.activityList = activityList;
    }

    public int getIdPerson(int idPerson){ return this.idPerson;}
}
