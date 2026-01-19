import javax.swing.*;
import java.awt.*;

public class ParkingLotButtonsGUI {

    private static ParkingLot parkingLot = new ParkingLot(); // Shared ParkingLot instance

    public static void main(String[] args) {
        //the main frame creation
        JFrame frame = new JFrame("Parking Lot Application");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout());

        loadMainMenu(frame); // Loads the main menu into the frame

        // Make the frame visible
        frame.setVisible(true);
    }

    public static void loadMainMenu(JFrame frame) {
        frame.getContentPane().removeAll();

        // Title label
        JLabel titleLabel = new JLabel("Parking Lot Application", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(titleLabel, BorderLayout.NORTH);

        // Main panel for buttons
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(2, 1, 10, 10)); // 2 rows, 1 column

        // Top row: Park and Exit buttons
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(1, 2, 10, 10)); // 1 row, 2 columns
        JButton parkButton = createStyledButton("Park");
        JButton exitButton = createStyledButton("Exit");
        topPanel.add(parkButton);
        topPanel.add(exitButton);

        //ActionListener to the "Park" button
        parkButton.addActionListener(e -> {
            frame.getContentPane().removeAll(); // Clears the current content
            new ParkingLotParkGUI(frame, parkingLot); // Passes shared ParkingLot to Park screen
            frame.revalidate();
            frame.repaint();
        });

        //ActionListener to the "Exit" button
        exitButton.addActionListener(e -> {
            frame.getContentPane().removeAll(); // Clear the current content
            new ParkingLotExitGUI(frame, parkingLot); // Open the Exit screen
            frame.revalidate();
            frame.repaint();
        });


        // Bottom row: Smaller buttons
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new GridLayout(1, 3, 10, 10)); // 1 row, 3 columns
        JButton listVehiclesButton = createStyledButton("List Parked Vehicles");
        listVehiclesButton.addActionListener(e -> {
            frame.getContentPane().removeAll(); // Clear current content
            new ParkingLotListGUI(frame, parkingLot); // Open the "List Parked Vehicles" screen
            frame.revalidate();
            frame.repaint();
        });


        //ActionListener to the "Show Available Spots" button
        JButton showAvailableSpotsButton = createStyledButton("Show Available Spots");
        showAvailableSpotsButton.addActionListener(e -> {
            frame.getContentPane().removeAll(); // Clear current content
            new ParkingLotAvailableSpotsGUI(frame, parkingLot); // Open the "Show Available Spots" screen
            frame.revalidate();
            frame.repaint();
        });

        JButton findSpotButton = createStyledButton("Find a Vehicle's Parking Spot");
        findSpotButton.addActionListener(e -> {
            frame.getContentPane().removeAll(); // Clear current content
            new ParkingLotFindSpotGUI(frame, parkingLot); // Open the "Find a Vehicle's Parking Spot" screen
            frame.revalidate();
            frame.repaint();
        });

        bottomPanel.add(listVehiclesButton);
        bottomPanel.add(showAvailableSpotsButton);
        bottomPanel.add(findSpotButton);

        // Add panels to the main panel
        mainPanel.add(topPanel);
        mainPanel.add(bottomPanel);

        // Add the main panel to the frame
        frame.add(mainPanel, BorderLayout.CENTER);



        frame.revalidate();
        frame.repaint();
    }

    // Helper method to create a styled button
    private static JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setOpaque(true); // Ensures background color is rendered
        button.setBorderPainted(false); // Removes button border
        button.setBackground(Color.BLUE); // Set background to blue
        button.setForeground(Color.WHITE); // Set font color to white
        button.setFont(new Font("Arial", Font.BOLD, 14)); // Set font style
        button.setFocusPainted(false); // Remove focus border
        return button;
    }
}
