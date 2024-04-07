package dt23.gabbers.model;

import org.springframework.beans.factory.annotation.Autowired;

public class Driver {
    private int idDriver;
    private boolean license;
    private boolean availabilityMonday;
    private boolean availabilityTuesday;
    private boolean availabilityWednesday;
    private boolean availabilityThursday;
    private boolean availabilityFriday;

    public Driver(int idDriver, boolean license, boolean availabilityMonday, boolean availabilityTuesday,
                  boolean availabilityWednesday, boolean availabilityThursday, boolean availabilityFriday) {
        this.idDriver = Person.getIdPerson();
        this.license = license;
        this.availabilityMonday = availabilityMonday;
        this.availabilityTuesday = availabilityTuesday;
        this.availabilityWednesday = availabilityWednesday;
        this.availabilityThursday = availabilityThursday;
        this.availabilityFriday = availabilityFriday;
    }

    public int getIdDriver() {
        return idDriver;
    }

    public void setIdDriver(int idDriver) {
        this.idDriver = idDriver;
    }

    public boolean hasLicense() {
        return license;
    }

    public void setLicense(boolean license) {
        this.license = license;
    }

    public boolean hasAvailabilityMonday() {
        return availabilityMonday;
    }

    public void setAvailabilityMonday(boolean availabilityMonday) {
        this.availabilityMonday = availabilityMonday;
    }

    public boolean hasAvailabilityTuesday() {
        return availabilityTuesday;
    }

    public void setAvailabilityTuesday(boolean availabilityTuesday) {
        this.availabilityTuesday = availabilityTuesday;
    }

    public boolean hasAvailabilityWednesday() {
        return availabilityWednesday;
    }

    public void setAvailabilityWednesday(boolean availabilityWednesday) {
        this.availabilityWednesday = availabilityWednesday;
    }

    public boolean hasAvailabilityThursday() {
        return availabilityThursday;
    }

    public void setAvailabilityThursday(boolean availabilityThursday) {
        this.availabilityThursday = availabilityThursday;
    }

    public boolean hasAvailabilityFriday() {
        return availabilityFriday;
    }

    public void setAvailabilityFriday(boolean availabilityFriday) {
        this.availabilityFriday = availabilityFriday;
    }
}
