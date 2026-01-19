public class VehicleSpotPair {
    private Vehicle vehicle;
    private String spotNumber;

    public VehicleSpotPair(Vehicle vehicle, String spotNumber) {
        this.vehicle = vehicle;
        this.spotNumber = spotNumber;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getSpotNumber() {
        return spotNumber;
    }

    @Override
    public String toString() {
        return "Vehicle [License Plate: " + vehicle.getLicensePlateNumber() +
                "] is parked at spot " + spotNumber;
    }
}
