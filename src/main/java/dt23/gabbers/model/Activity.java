package dt23.gabbers.model;

import java.time.LocalDateTime;
import java.util.List;

public class Activity {
    // Attributes
    private int idActivity;
    private String activityName;
    private int minimumParticipants;
    private int maximumParticipants;
    private String zipCode;
    private String houseNumber;
    private double price;
    private LocalDateTime startActivity;
    private LocalDateTime endActivity;
    private String ageCategory;
    private List<Participant> participantList;

    // Constructors
    private Activity(int idActivity, String activityName, int minimumParticipants, int maximumParticipants, String zipCode,
                     String houseNumber, double price, LocalDateTime startActivity, LocalDateTime endActivity,
                     String ageCategory, List<Participant> participantList) {
        this.idActivity = idActivity;
        this.activityName = activityName;
        this.minimumParticipants = minimumParticipants;
        this.maximumParticipants = maximumParticipants;
        this.zipCode = zipCode;
        this.houseNumber = houseNumber;
        this.price = price;
        this.startActivity = startActivity;
        this.endActivity = endActivity;
        this.ageCategory = ageCategory;
        this.participantList = participantList;
    }

    public Activity(String activityName, int minimumParticipants, int maximumParticipants, String zipCode, String houseNumber,
                    double price, LocalDateTime startActivity, LocalDateTime endActivity, String ageCategory) {
        this(0, activityName, minimumParticipants, maximumParticipants, zipCode, houseNumber, price,
                startActivity, endActivity, ageCategory, null);
    }

    public Activity() {
    }

    // Methods
    @Override
    public String toString() {
        return "Activity{" +
                "idActivity=" + idActivity +
                ", activityName='" + activityName + '\'' +
                ", minimumParticipants=" + minimumParticipants +
                ", maximumParticipants=" + maximumParticipants +
                ", zipCode='" + zipCode + '\'' +
                ", houseNumber='" + houseNumber + '\'' +
                ", price=" + price +
                ", startActivity=" + startActivity +
                ", endActivity=" + endActivity +
                ", ageCategory='" + ageCategory + '\'' +
                '}';
    }


    // Getters & setters
    public int getIdActivity() {
        return idActivity;
    }

    public void setIdActivity(int idActivity) {
        this.idActivity = idActivity;
    }

    public String getActivityName() {
        return activityName;
    }

    public void setActivityName(String activityName) {
        this.activityName = activityName;
    }

    public int getMinimumParticipants() {
        return minimumParticipants;
    }

    public void setMinimumParticipants(int minimumParticipants) {
        this.minimumParticipants = minimumParticipants;
    }

    public int getMaximumParticipants() {
        return maximumParticipants;
    }

    public void setMaximumParticipants(int maximumParticipants) {
        this.maximumParticipants = maximumParticipants;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getHouseNumber() {
        return houseNumber;
    }

    public void setHouseNumber(String houseNumber) {
        this.houseNumber = houseNumber;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDateTime getStartActivity() {
        return startActivity;
    }

    public void setStartActivity(LocalDateTime startActivity) {
        this.startActivity = startActivity;
    }

    public LocalDateTime getEndActivity() {
        return endActivity;
    }

    public void setEndActivity(LocalDateTime endActivity) {
        this.endActivity = endActivity;
    }

    public String getAgeCategory() {
        return ageCategory;
    }

    public void setAgeCategory(String ageCategory) {
        this.ageCategory = ageCategory;
    }
}
