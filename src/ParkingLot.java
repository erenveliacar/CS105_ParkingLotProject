import java.util.ArrayList;
import java.util.Collections;

public class ParkingLot {
    private ArrayList<ParkingSpot> carSpots = new ArrayList<>();
    private ArrayList<ParkingSpot> electricCarSpots = new ArrayList<>();
    private ArrayList<ParkingSpot> motorcycleSpots = new ArrayList<>();
    private ArrayList<VehicleSpotPair> parkedVehicles = new ArrayList<>(); // Tracks vehicle-spot pairs

    // Constructor
    public ParkingLot() {
        for (int i = 1; i <= 200; i++) {
            String spotNumber = "P";
            if (i < 10) {
                spotNumber += "00" + i; // Adds two leading zeros for single-digit numbers
            } else if (i < 100) {
                spotNumber += "0" + i;  // Adds one leading zero for two-digit numbers
            } else {
                spotNumber += i;       // No leading zeros for three-digit numbers
            }
            carSpots.add(new ParkingSpot(spotNumber));
        }

        for (int i = 1; i <= 10; i++) {
            String spotNumber = "E";
            if (i < 10) {
                spotNumber += "00" + i;
            } else if (i < 100) {
                spotNumber += "0" + i;
            } else {
                spotNumber += i;
            }
            electricCarSpots.add(new ParkingSpot(spotNumber));
        }

        for (int i = 1; i <= 50; i++) {
            String spotNumber = "M";
            if (i < 10) {
                spotNumber += "00" + i;
            } else if (i < 100) {
                spotNumber += "0" + i;
            } else {
                spotNumber += i;
            }
            motorcycleSpots.add(new ParkingSpot(spotNumber));
        }
    }

    private ArrayList<ParkingSpot> getSpotsByVehicleType(Vehicle vehicle) {
        if (vehicle instanceof ElectricCar) {
            return electricCarSpots;
        } else if (vehicle instanceof Car) {
            return carSpots;
        } else if (vehicle instanceof Motorcycle) {
            return motorcycleSpots;
        }
        return null;
    }

    public String assignSpot(Vehicle vehicle) {
        ArrayList<ParkingSpot> spots = getSpotsByVehicleType(vehicle);

        // Shuffle the list of spots to randomize the selection
        Collections.shuffle(spots);

        for (ParkingSpot spot : spots) {
            if (!spot.isOccupied()) { // Check if the spot is available
                spot.parkVehicle(vehicle); // Park the vehicle in the spot
                parkedVehicles.add(new VehicleSpotPair(vehicle, spot.getSpotNumber())); // Track the vehicle-spot pair
                return spot.getSpotNumber(); // Return the assigned spot number
            }
        }

        return "No available spots for this vehicle type.";
    }

    public void releaseSpot(String spotNumber) {
        ArrayList<ParkingSpot> allSpots = new ArrayList<>();
        allSpots.addAll(carSpots);
        allSpots.addAll(electricCarSpots);
        allSpots.addAll(motorcycleSpots);

        for (ParkingSpot spot : allSpots) {
            if (spot.getSpotNumber().equals(spotNumber)) {
                spot.releaseSpot(); // Free up the spot
                break;
            }
        }

        // Remove the corresponding vehicle-spot pair
        parkedVehicles.removeIf(pair -> pair.getSpotNumber().equals(spotNumber));
    }
    public boolean releaseSpotByLicensePlate(String licensePlate) {
        for (VehicleSpotPair pair : parkedVehicles) {
            if (pair.getVehicle().getLicensePlateNumber().equals(licensePlate)) {
                String spotNumber = pair.getSpotNumber();
                // Release the spot
                for (ParkingSpot spot : getAllSpots()) {
                    if (spot.getSpotNumber().equals(spotNumber)) {
                        spot.releaseSpot();
                        parkedVehicles.remove(pair); // Remove the vehicle-spot pair
                        return true;
                    }
                }
            }
        }
        return false; // Vehicle not found
    }

    // Helper method to get all parking spots
    private ArrayList<ParkingSpot> getAllSpots() {
        ArrayList<ParkingSpot> allSpots = new ArrayList<>();
        allSpots.addAll(carSpots);
        allSpots.addAll(electricCarSpots);
        allSpots.addAll(motorcycleSpots);
        return allSpots;
    }


    public void displayParkedVehicles() {
        System.out.println("Parked Vehicles:");
        for (VehicleSpotPair pair : parkedVehicles) {
            System.out.println(pair);
        }
    }

    // In ParkingLot class
    public ArrayList<VehicleSpotPair> getParkedVehicles() {
        return parkedVehicles;
    }
    public int getAvailableSpots(String vehicleType) {
        ArrayList<ParkingSpot> spots;
        switch (vehicleType) {
            case "Car":
                spots = carSpots;
                break;
            case "Electric Car":
                spots = electricCarSpots;
                break;
            case "Motorcycle":
                spots = motorcycleSpots;
                break;
            default:
                return 0; // Invalid type
        }

        // Count the number of unoccupied spots
        int availableSpots = 0;
        for (ParkingSpot spot : spots) {
            if (!spot.isOccupied()) {
                availableSpots++;
            }
        }
        return availableSpots;
    }
    public String findSpotByLicensePlate(String licensePlate) {
        for (VehicleSpotPair pair : parkedVehicles) {
            if (pair.getVehicle().getLicensePlateNumber().equalsIgnoreCase(licensePlate)) {
                return pair.getSpotNumber();
            }
        }
        return null; // Not found
    }

}
