package dt23.gabbers.model;
public class Bus {
    private String numberPlateBus;
    private int idPerson;
    private int capacity;



    // Constructor
    public Bus(String numberPlateBus,int idPerson, int capacity) {
        this.numberPlateBus = numberPlateBus;
        this.idPerson = idPerson;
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

    public void setDriver(Driver driver) {
        this.driver = driver.getIdPerson();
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
                ", capacity=" + capacity +
                '}';
    }
}