package dt23.gabbers.model;

import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

public class Activity {
    // Attributes
    private int idActivity;
    private String activityName;
    private int minimumParticipants;
    private int maximumParticipants;
    private String location;
    private double price;
    private LocalDateTime startActivity;
    private LocalDateTime endActivity;
    private String ageCategory;

    // Constructors
    public Activity(int idActivity, String activityName, int minimumParticipants, int maximumParticipants, String location, double price, LocalDateTime startActivity, LocalDateTime endActivity, String ageCategory) {
        this.idActivity = idActivity;
        this.activityName = activityName;
        this.minimumParticipants = minimumParticipants;
        this.maximumParticipants = maximumParticipants;
        this.location = location;
        this.price = price;
        this.startActivity = startActivity;
        this.endActivity = endActivity;
        this.ageCategory = ageCategory;
    }

    // Methods
    @Override
    public String toString() {
        return "Activity{" +
                "idActivity=" + idActivity +
                ", activityName='" + activityName + '\'' +
                ", minimumParticipants=" + minimumParticipants +
                ", maximumParticipants=" + maximumParticipants +
                ", location='" + location + '\'' +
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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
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
