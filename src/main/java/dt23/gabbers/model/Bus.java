package dt23.gabbers.model;
public class Bus {
    private String numberPlateBus;
    private Driver driver;
    private int capacity;

    // Constructor
    public Bus(String numberPlateBus, int capacity, Driver driver) {
        this.numberPlateBus = numberPlateBus;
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

   //  Method


    @Override
    public String toString() {
        return "Bus{" +
                "numberPlateBus='" + numberPlateBus + '\'' +
                ", capacity=" + capacity +
                ", driver=" + (driver != null ? driver.toString() : "null") +
                '}';
//    @Override
//    public String toString() {
//        return "Bus{" +
//                "numberPlateBus='" + numberPlateBus + '\'' +
//                ", driver=" + driver +
//                ", capacity=" + capacity +
//                '}';
    }


}


