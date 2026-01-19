import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class ParkingLotAvailableSpotsGUI {

    private ParkingLot parkingLot;

    public ParkingLotAvailableSpotsGUI(JFrame frame, ParkingLot parkingLot) {
        this.parkingLot = parkingLot;

        // Create the main panel
        JPanel spotsPanel = new JPanel(new BorderLayout());
        spotsPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Title
        JLabel titleLabel = new JLabel("Available Spots", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        spotsPanel.add(titleLabel, BorderLayout.NORTH);

        // Spots details panel
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new GridLayout(3, 2, 10, 10)); // 3 rows, 2 columns for type and available spots

        // Car spots
        JLabel carLabel = new JLabel("Car:");
        carLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JTextField carSpotsField = createSpotsField(parkingLot.getAvailableSpots("Car") + " spots available");
        detailsPanel.add(carLabel);
        detailsPanel.add(carSpotsField);

        // Motorcycle spots
        JLabel motorcycleLabel = new JLabel("Motorcycle:");
        motorcycleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JTextField motorcycleSpotsField = createSpotsField(parkingLot.getAvailableSpots("Motorcycle") + " spots available");
        detailsPanel.add(motorcycleLabel);
        detailsPanel.add(motorcycleSpotsField);

        // Electric car spots
        JLabel electricCarLabel = new JLabel("Electric Car:");
        electricCarLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JTextField electricCarSpotsField = createSpotsField(parkingLot.getAvailableSpots("Electric Car") + " spots available");
        detailsPanel.add(electricCarLabel);
        detailsPanel.add(electricCarSpotsField);

        spotsPanel.add(detailsPanel, BorderLayout.CENTER);

        // Return to home button
        JButton returnHomeButton = createStyledButton("Return Home");
        returnHomeButton.addActionListener(e -> {
            frame.getContentPane().removeAll();
            ParkingLotButtonsGUI.loadMainMenu(frame);
            frame.revalidate();
            frame.repaint();
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        bottomPanel.add(returnHomeButton);
        spotsPanel.add(bottomPanel, BorderLayout.PAGE_END);

        // Set the panel in the frame
        frame.getContentPane().add(spotsPanel);
        frame.revalidate();
        frame.repaint();
    }

    // Helper method to create styled fields for spots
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
