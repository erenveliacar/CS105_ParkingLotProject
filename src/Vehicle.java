public abstract class Vehicle {
    private String licensePlateNumber;

    public Vehicle(String licensePlateNumber) {
        this.licensePlateNumber = licensePlateNumber;
    }

    public String getLicensePlateNumber() {
        return licensePlateNumber;
    }

    public abstract String getType(); // Abstract method to get the vehicle type
}
