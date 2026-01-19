import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Comparator;
import java.util.List;

public class ParkingLotListGUI {

    private ParkingLot parkingLot;

    public ParkingLotListGUI(JFrame frame, ParkingLot parkingLot) {
        this.parkingLot = parkingLot;

        // Main panel with border layout
        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Title label
        JLabel titleLabel = new JLabel("Parked Vehicles", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        listPanel.add(titleLabel, BorderLayout.NORTH);

        // Sorting panel with dropdown and button
        JPanel sortPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JLabel sortByLabel = new JLabel("Sort By:");
        sortByLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JComboBox<String> sortOptions = new JComboBox<>(new String[]{"Type", "Plate Number", "Spot Number"});
        JButton sortButton = createStyledButton("Sort");

        sortPanel.add(sortByLabel);
        sortPanel.add(sortOptions);
        sortPanel.add(sortButton);
        listPanel.add(sortPanel, BorderLayout.NORTH);

        // Table for displaying parked vehicles
        String[] columnNames = {"Type", "Plate Number", "Spot Number"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable vehicleTable = new JTable(tableModel);
        vehicleTable.setRowHeight(20);
        vehicleTable.setFont(new Font("Arial", Font.PLAIN, 12));
        vehicleTable.setPreferredScrollableViewportSize(new Dimension(300, 100)); // Set compact size

        JScrollPane scrollPane = new JScrollPane(vehicleTable);
        scrollPane.setPreferredSize(new Dimension(320, 120)); // Compact scroll pane size
        listPanel.add(scrollPane, BorderLayout.CENTER);

        // Populate the table with parked vehicles
        List<VehicleSpotPair> parkedVehicles = parkingLot.getParkedVehicles();
        for (VehicleSpotPair pair : parkedVehicles) {
            Vehicle vehicle = pair.getVehicle();
            String type = vehicle.getClass().getSimpleName();
            String plateNumber = vehicle.getLicensePlateNumber();
            String spotNumber = pair.getSpotNumber();
            tableModel.addRow(new Object[]{type, plateNumber, spotNumber});
        }

        // Sort button action
        sortButton.addActionListener(e -> {
            String selectedOption = (String) sortOptions.getSelectedItem();
            parkedVehicles.sort(getComparator(selectedOption));
            tableModel.setRowCount(0); // Clear existing rows
            for (VehicleSpotPair pair : parkedVehicles) {
                Vehicle vehicle = pair.getVehicle();
                String type = vehicle.getClass().getSimpleName();
                String plateNumber = vehicle.getLicensePlateNumber();
                String spotNumber = pair.getSpotNumber();
                tableModel.addRow(new Object[]{type, plateNumber, spotNumber});
            }
        });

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
        listPanel.add(bottomPanel, BorderLayout.PAGE_END);

        // Set the panel in the frame
        frame.getContentPane().add(listPanel);
        frame.revalidate();
        frame.repaint();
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

    // Helper method to get the comparator based on the selected sorting option
    private Comparator<VehicleSpotPair> getComparator(String sortBy) {
        switch (sortBy) {
            case "Type":
                return Comparator.comparing(pair -> pair.getVehicle().getClass().getSimpleName());
            case "Plate Number":
                return Comparator.comparing(pair -> pair.getVehicle().getLicensePlateNumber());
            case "Spot Number":
                return Comparator.comparing(VehicleSpotPair::getSpotNumber);
            default:
                return Comparator.comparing(pair -> pair.getVehicle().getClass().getSimpleName());
        }
    }
}
