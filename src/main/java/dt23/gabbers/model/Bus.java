package dt23.gabbers.model;
public class Bus {
        private String numberPlateBus;
        private int idPerson;
        private Driver driver;
        private int capacity;

        // Constructor
        public Bus(String numberPlateBus, int idPerson, Driver driver, int capacity) {
            this.numberPlateBus = numberPlateBus;
            this.idPerson = idPerson;
            this.driver = driver;
            this.capacity = capacity;
        }

        // Getters and setters
        public String getNumberPlateBus() {
            return numberPlateBus;
        }

        public void setNumberPlateBus(String numberPlateBus) {
            this.numberPlateBus = numberPlateBus;
        }

        public int getIdPerson() {
            return idPerson;
        }

        public void setIdPerson(int idPerson) {
            this.idPerson = idPerson;
        }

        public Driver getDriver() {
            return driver;
        }

        public void setDriver(Driver driver) {
            this.driver = driver;
        }

        public int getCapacity() {
            return capacity;
        }

        public void setCapacity(int capacity) {
            this.capacity = capacity;
        }

        // Method
        @Override
        public String toString() {
            return "Bus{" +
                    "numberPlateBus='" + numberPlateBus + '\'' +
                    ", idPerson=" + idPerson +
                    ", driver=" + driver +
                    ", capacity=" + capacity +
                    '}';
        }
    }
