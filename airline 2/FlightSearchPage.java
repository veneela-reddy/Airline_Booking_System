package airline;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FlightSearchPage extends JFrame {

    JTextField sourceField, destinationField;
    JTable table;
    DefaultTableModel model;

    public FlightSearchPage() {

        setTitle("Flight Search");
        setSize(950, 500);
        setLayout(new BorderLayout());

        // 🔹 Top Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 3, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Search Flights"));

        panel.add(new JLabel("Source:"));
        sourceField = new JTextField();
        panel.add(sourceField);

        panel.add(new JLabel("Destination:"));
        destinationField = new JTextField();
        panel.add(destinationField);

        JButton searchBtn = new JButton("Search");
        searchBtn.setBackground(new Color(0, 123, 255));
        searchBtn.setForeground(Color.WHITE);
        panel.add(searchBtn);

        add(panel, BorderLayout.NORTH);

        // 🔹 Table
        model = new DefaultTableModel();

        model.setColumnIdentifiers(new String[]{
                "Flight ID", "Airline", "Source", "Destination",
                "Departure", "Arrival", "Duration",
                "Price", "Stops", "Layover", "Seats"
        });

        table = new JTable(model);
        table.setRowHeight(25);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // 🔹 Button
        JButton bookBtn = new JButton("Proceed");
        bookBtn.setBackground(new Color(40, 167, 69));
        bookBtn.setForeground(Color.WHITE);
        add(bookBtn, BorderLayout.SOUTH);

        // 🔹 Actions
        searchBtn.addActionListener(e -> searchFlights());
        bookBtn.addActionListener(e -> proceedBooking());

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // 🔍 SEARCH FLIGHTS
    void searchFlights() {

        if (sourceField.getText().isEmpty() || destinationField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter source and destination!");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM flights WHERE source=? AND destination=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, sourceField.getText());
            ps.setString(2, destinationField.getText());

            ResultSet rs = ps.executeQuery();

            model.setRowCount(0);

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("flight_id"),
                        rs.getString("airline"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getString("departure_time"),
                        rs.getString("arrival_time"),
                        rs.getString("duration"),
                        rs.getInt("price"),
                        rs.getString("stops"),
                        rs.getString("layover"),
                        rs.getInt("seats")
                });
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // 🎟️ PROCEED TO BOOKING
    void proceedBooking() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a flight!");
            return;
        }

        int flightId = (int) model.getValueAt(selectedRow, 0);
        int availableSeats = (int) model.getValueAt(selectedRow, 10);
        int pricePerSeat = (int) model.getValueAt(selectedRow, 7);

        String seatInput = JOptionPane.showInputDialog(this, "Enter number of seats:");

        int seatsRequested;

        try {
            seatsRequested = Integer.parseInt(seatInput);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid number!");
            return;
        }

        if (seatsRequested > availableSeats) {
            JOptionPane.showMessageDialog(this, "Not enough seats available!");
            return;
        }

        // 🚀 Move to Passenger Details Page
        new PassengerDetailsPage(flightId, seatsRequested);

    }
}