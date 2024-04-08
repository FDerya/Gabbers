package dt23.gabbers.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Participant extends Person {
    private String zipCode;
    private String ageCategory;
    private int idPerson;

    public Participant(int idPerson, String zipCode, String ageCategory, List<Activity> activityList) {
        this.idPerson = Person.getIdPerson();
        this.zipCode = zipCode;
        this.ageCategory = ageCategory;
        this.activityList = activityList;
    }

    public Participant() {
        this(0, null, null, null);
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

    public int getIdPerson(int idPerson){ return this.idPerson;}
}
