import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class ParkingLotFindSpotGUI {

    private ParkingLot parkingLot;

    public ParkingLotFindSpotGUI(JFrame frame, ParkingLot parkingLot) {
        this.parkingLot = parkingLot;

        // Main panel
        JPanel findSpotPanel = new JPanel(new BorderLayout());
        findSpotPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Title
        JLabel titleLabel = new JLabel("Find a Vehicle's Spot", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        findSpotPanel.add(titleLabel, BorderLayout.NORTH);

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        JLabel licensePlateLabel = new JLabel("License Plate Number:");
        licensePlateLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JTextField licensePlateField = new JTextField(15);

        JButton findButton = createStyledButton("Find");

        JLabel parkingSpotLabel = new JLabel("Parking Spot is:");
        parkingSpotLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JTextField parkingSpotField = createSpotsField(""); // For displaying the result
        parkingSpotField.setEditable(false);

        inputPanel.add(licensePlateLabel);
        inputPanel.add(licensePlateField);
        inputPanel.add(parkingSpotLabel);
        inputPanel.add(parkingSpotField);

        findSpotPanel.add(inputPanel, BorderLayout.CENTER);

        // Find button action
        findButton.addActionListener(e -> {
            String licensePlate = licensePlateField.getText();
            if (licensePlate.isEmpty()) {
                parkingSpotField.setText("Please enter a license plate number.");
                return;
            }

            String spotNumber = parkingLot.findSpotByLicensePlate(licensePlate);
            if (spotNumber == null) {
                parkingSpotField.setText("Vehicle not found.");
            } else {
                parkingSpotField.setText(spotNumber);
            }
        });

        // Button panel for Find and Return Home
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.add(findButton);

        JButton returnHomeButton = createStyledButton("Return Home");
        returnHomeButton.addActionListener(e -> {
            frame.getContentPane().removeAll();
            ParkingLotButtonsGUI.loadMainMenu(frame);
            frame.revalidate();
            frame.repaint();
        });
        buttonPanel.add(returnHomeButton);

        findSpotPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Set the panel in the frame
        frame.getContentPane().add(findSpotPanel);
        frame.revalidate();
        frame.repaint();
    }

    // Helper method to create styled fields for results
    private JTextField createSpotsField(String text) {
        JTextField field = new JTextField(text);
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setHorizontalAlignment(JTextField.CENTER);
        field.setEditable(false); // Non-editable field
        field.setBackground(Color.WHITE);
        field.setBorder(new LineBorder(Color.GRAY, 1, true)); // Rounded border
        return field;
    }

    // Helper method to create a styled button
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
