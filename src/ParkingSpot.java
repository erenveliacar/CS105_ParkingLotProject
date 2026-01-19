public class ParkingSpot {
    private String spotNumber; // e.g., "P001", "E001", "M001"
    private boolean isOccupied;
    private Vehicle parkedVehicle;

    public ParkingSpot(String spotNumber) {
        this.spotNumber = spotNumber;
        this.isOccupied = false;
        this.parkedVehicle = null;
    }

    public String getSpotNumber() {
        return spotNumber;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public void parkVehicle(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
    }

    public void releaseSpot() {
        this.parkedVehicle = null;
        this.isOccupied = false;
    }
}
