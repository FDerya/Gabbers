package dt23.gabbers.model;

public class Driver {
    private int idPerson;
    private boolean license;
    private boolean availabilityMonday;
    private boolean availabilityTuesday;
    private boolean availabilityWednesday;
    private boolean availabilityThursday;
    private boolean availabilityFriday;

    public Driver(int idPerson, boolean license, boolean availabilityMonday, boolean availabilityTuesday,
                  boolean availabilityWednesday, boolean availabilityThursday, boolean availabilityFriday) {
        this.idPerson = Person.getIdPerson();
        this.license = license;
        this.availabilityMonday = availabilityMonday;
        this.availabilityTuesday = availabilityTuesday;
        this.availabilityWednesday = availabilityWednesday;
        this.availabilityThursday = availabilityThursday;
        this.availabilityFriday = availabilityFriday;
    }

    public int getIdPerson() {
        return idPerson;
    }

    public void setIdPerson(int idPerson) {
        this.idPerson = idPerson;
    }

    public boolean isLicense() {
        return license;
    }

    public void setLicense(boolean license) {
        this.license = license;
    }

    public boolean isAvailabilityMonday() {
        return availabilityMonday;
    }

    public void setAvailabilityMonday(boolean availabilityMonday) {
        this.availabilityMonday = availabilityMonday;
    }

    public boolean isAvailabilityTuesday() {
        return availabilityTuesday;
    }

    public void setAvailabilityTuesday(boolean availabilityTuesday) {
        this.availabilityTuesday = availabilityTuesday;
    }

    public boolean isAvailabilityWednesday() {
        return availabilityWednesday;
    }

    public void setAvailabilityWednesday(boolean availabilityWednesday) {
        this.availabilityWednesday = availabilityWednesday;
    }

    public boolean isAvailabilityThursday() {
        return availabilityThursday;
    }

    public void setAvailabilityThursday(boolean availabilityThursday) {
        this.availabilityThursday = availabilityThursday;
    }

    public boolean isAvailabilityFriday() {
        return availabilityFriday;
    }

    public void setAvailabilityFriday(boolean availabilityFriday) {
        this.availabilityFriday = availabilityFriday;
    }
}
