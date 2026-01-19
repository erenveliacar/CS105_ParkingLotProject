import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class ParkingLotParkGUI {

    private ParkingLot parkingLot;

    public ParkingLotParkGUI(JFrame frame, ParkingLot parkingLot) {
        this.parkingLot = parkingLot; // Use shared ParkingLot instance

        // Create the park panel
        JPanel parkPanel = new JPanel();
        parkPanel.setLayout(new GridBagLayout()); // Use GridBagLayout for flexible alignment
        parkPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Add padding between components

        // Vehicle type dropdown
        JLabel vehicleTypeLabel = new JLabel("Vehicle Type:");
        JComboBox<String> vehicleTypeDropdown = new JComboBox<>(new String[]{"Car", "Electric Car", "Motorcycle"});

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        parkPanel.add(vehicleTypeLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        parkPanel.add(vehicleTypeDropdown, gbc);

        // License plate input
        JLabel licensePlateLabel = new JLabel("License Plate Number:");
        JTextField licensePlateField = new JTextField(15);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.NONE;
        parkPanel.add(licensePlateLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        parkPanel.add(licensePlateField, gbc);

        // Check availability button
        JButton checkAvailabilityButton = createStyledButton("Check Availability");

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        parkPanel.add(checkAvailabilityButton, gbc);

        JLabel resultLabel = new JLabel("", JLabel.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        parkPanel.add(resultLabel, gbc);

        // Action for Check Availability button
        checkAvailabilityButton.addActionListener(e -> {
            String selectedVehicleType = (String) vehicleTypeDropdown.getSelectedItem();
            String licensePlate = licensePlateField.getText();

            if (licensePlate.isEmpty()) {
                resultLabel.setText("Please enter a license plate number.");
                return;
            }

            Vehicle vehicle;
            switch (selectedVehicleType) {
                case "Car":
                    vehicle = new Car(licensePlate);
                    break;
                case "Electric Car":
                    vehicle = new ElectricCar(licensePlate);
                    break;
                case "Motorcycle":
                    vehicle = new Motorcycle(licensePlate);
                    break;
                default:
                    resultLabel.setText("Invalid vehicle type.");
                    return;
            }

            String spotNumber = parkingLot.assignSpot(vehicle);
            if (spotNumber.equals("No available spots for this vehicle type.")) {
                resultLabel.setText("No available spots found for " + selectedVehicleType);
            } else {
                resultLabel.setText("Your Spot Number is " + spotNumber);
            }
        });

        // Return to home button
        JButton returnHomeButton = createStyledButton("Return Home");

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        parkPanel.add(returnHomeButton, gbc);

        // Action for Return Home button
        returnHomeButton.addActionListener(e -> {
            frame.getContentPane().removeAll(); // Clear current content
            ParkingLotButtonsGUI.loadMainMenu(frame); // Reload the main menu
            frame.revalidate();
            frame.repaint();
        });

        // Set the park panel in the frame
        frame.getContentPane().add(parkPanel);
        frame.revalidate();
        frame.repaint();
    }

    // Helper method to create a styled button with rounded shape, blue background, and white font
    private static JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setOpaque(true);
        button.setBackground(Color.BLUE); // Blue background
        button.setForeground(Color.WHITE); // White font
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14)); // Bold white font
        button.setBorder(new LineBorder(Color.BLUE, 2, true)); // Rounded border
        return button;
    }
}
