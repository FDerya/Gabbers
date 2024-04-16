package dt23.gabbers.model;

public class Driver extends Person {
    private boolean license;
    private boolean availabilityMonday;
    private boolean availabilityTuesday;
    private boolean availabilityWednesday;
    private boolean availabilityThursday;
    private boolean availabilityFriday;

    public Driver(int idPerson, String userName, String password, String firstName, String prefix, String surName,
                  String email, String phoneNumber, boolean license, boolean availabilityMonday,
                  boolean availabilityTuesday, boolean availabilityWednesday, boolean availabilityThursday,
                  boolean availabilityFriday) {
        super(idPerson, userName, password, firstName, prefix, surName, email, phoneNumber);
        this.license = license;
        this.availabilityMonday = availabilityMonday;
        this.availabilityTuesday = availabilityTuesday;
        this.availabilityWednesday = availabilityWednesday;
        this.availabilityThursday = availabilityThursday;
        this.availabilityFriday = availabilityFriday;
    }

    @Override
    public String toString() {
        String personInfo = super.toString();
        return "Driver{" +
                "idDriver=" + getIdPerson() +
                ", license=" + license +
                ", availabilityMonday=" + availabilityMonday +
                ", availabilityTuesday=" + availabilityTuesday +
                ", availabilityWednesday=" + availabilityWednesday +
                ", availabilityThursday=" + availabilityThursday +
                ", availabilityFriday=" + availabilityFriday +
                ", personInfo=" + personInfo +
                '}';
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
