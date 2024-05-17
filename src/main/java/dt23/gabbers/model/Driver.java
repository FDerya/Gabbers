package dt23.gabbers.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Driver extends Person {
    @JsonProperty("license")
    private boolean license;
    @JsonProperty("availabilityMonday")
    private boolean availabilityMonday;
    @JsonProperty("availabilityTuesday")
    private boolean availabilityTuesday;
    @JsonProperty("availabilityWednesday")
    private boolean availabilityWednesday;
    @JsonProperty("availabilityThursday")
    private boolean availabilityThursday;
    @JsonProperty("availabilityFriday")
    private boolean availabilityFriday;

    public Driver(int idPerson, String firstname, String prefix, String surname, String password,
                  String email, String phoneNumber, boolean license, boolean availabilityMonday,
                  boolean availabilityTuesday, boolean availabilityWednesday, boolean availabilityThursday,
                  boolean availabilityFriday) {
        super(idPerson, password, firstname, prefix, surname, email, phoneNumber);

            this.license = license;
            this.availabilityMonday = availabilityMonday;
            this.availabilityTuesday = availabilityTuesday;
            this.availabilityWednesday = availabilityWednesday;
            this.availabilityThursday = availabilityThursday;
            this.availabilityFriday = availabilityFriday;
        }


//            public Driver() {
//                    this(0, null, null, null, null,
//                            null, true, false, false, false,
//                            false, false);
//                }
//
//            public Driver(int i, Object o, Object o1, Object o2, Object o3, Object o4, boolean b, boolean b1, boolean b2, boolean b3, boolean b4, boolean b5) {
//            }

    @Override
        public String toString () {
            String personInfo = super.toString();
            return "Driver{" +
                    "idPerson=" + getIdPerson() +
                    ", license=" + license +
                    ", availabilityMonday=" + availabilityMonday +
                    ", availabilityTuesday=" + availabilityTuesday +
                    ", availabilityWednesday=" + availabilityWednesday +
                    ", availabilityThursday=" + availabilityThursday +
                    ", availabilityFriday=" + availabilityFriday +
                    ", personInfo=" + personInfo +
                    '}';
        }


        public boolean hasLicense () {
            return license;
        }

        public void setLicense ( boolean license){
            this.license = license;
        }

        public boolean hasAvailabilityMonday () {
            return availabilityMonday;
        }

        public void setAvailabilityMonday ( boolean availabilityMonday){
            this.availabilityMonday = availabilityMonday;
        }

        public boolean hasAvailabilityTuesday () {
            return availabilityTuesday;
        }

        public void setAvailabilityTuesday ( boolean availabilityTuesday){
            this.availabilityTuesday = availabilityTuesday;
        }

        public boolean hasAvailabilityWednesday () {
            return availabilityWednesday;
        }

        public void setAvailabilityWednesday ( boolean availabilityWednesday){
            this.availabilityWednesday = availabilityWednesday;
        }

        public boolean hasAvailabilityThursday () {
            return availabilityThursday;
        }

        public void setAvailabilityThursday ( boolean availabilityThursday){
            this.availabilityThursday = availabilityThursday;
        }

        public boolean hasAvailabilityFriday () {
            return availabilityFriday;
        }

        public void setAvailabilityFriday ( boolean availabilityFriday){
            this.availabilityFriday = availabilityFriday;
        }

    }