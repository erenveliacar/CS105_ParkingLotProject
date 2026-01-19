import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class ParkingLotExitGUI {

    private ParkingLot parkingLot;

    public ParkingLotExitGUI(JFrame frame, ParkingLot parkingLot) {
        this.parkingLot = parkingLot; // Use shared ParkingLot instance

        // Create the exit panel
        JPanel exitPanel = new JPanel();
        exitPanel.setLayout(new GridBagLayout()); // Use GridBagLayout for flexible alignment
        exitPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Add padding between components

        // Title
        JLabel exitTitleLabel = new JLabel("Exit", JLabel.CENTER);
        exitTitleLabel.setFont(new Font("Arial", Font.BOLD, 18));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        exitPanel.add(exitTitleLabel, gbc);

        // License plate input
        JLabel licensePlateLabel = new JLabel("License Plate Number:");
        JTextField licensePlateField = new JTextField(15);
        JButton findButton = createStyledButton("Find");

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        exitPanel.add(licensePlateLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        exitPanel.add(licensePlateField, gbc);

        gbc.gridx = 2;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        exitPanel.add(findButton, gbc);

        JLabel resultLabel = new JLabel("", JLabel.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        exitPanel.add(resultLabel, gbc);

        // Action for Find button
        findButton.addActionListener(e -> {
            String licensePlate = licensePlateField.getText();

            if (licensePlate.isEmpty()) {
                resultLabel.setText("Please enter a license plate number.");
                return;
            }

            // Release spot if the vehicle exists
            boolean isReleased = parkingLot.releaseSpotByLicensePlate(licensePlate);
            if (isReleased) {
                resultLabel.setText("Vehicle removed successfully.");
            } else {
                resultLabel.setText("Vehicle not found.");
            }
        });

        // Return to home button
        JButton returnHomeButton = createStyledButton("Return Home");

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        exitPanel.add(returnHomeButton, gbc);

        // Action for Return Home button
        returnHomeButton.addActionListener(e -> {
            frame.getContentPane().removeAll(); // Clear current content
            ParkingLotButtonsGUI.loadMainMenu(frame); // Reload the main menu
            frame.revalidate();
            frame.repaint();
        });

        // Set the exit panel in the frame
        frame.getContentPane().add(exitPanel);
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
