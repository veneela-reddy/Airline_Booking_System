package airline;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewBookingsPage extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewBookingsPage() {

        setTitle("My Bookings");
        setSize(600, 400);
        setLayout(new BorderLayout());

        // 🔹 Table setup
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
    "Booking ID", "Flight ID", "Passenger Name", "Seats Booked", "Payment Status"
});

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // 🔹 Buttons
        JButton refreshBtn = new JButton("Refresh");
        JButton cancelBtn = new JButton("Cancel Booking");

        JPanel panel = new JPanel();
        panel.add(refreshBtn);
        panel.add(cancelBtn);

        add(panel, BorderLayout.SOUTH);

        // 🔹 Actions
        refreshBtn.addActionListener(e -> loadBookings());
        cancelBtn.addActionListener(e -> cancelBooking());

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        loadBookings(); // load initially
    }

    // 🔍 Load bookings
    void loadBookings() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM bookings WHERE user_id = 1"; // temp user
            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
    rs.getInt("booking_id"),
    rs.getInt("flight_id"),
    rs.getString("passenger_name"),
    rs.getInt("seats_booked"),
    rs.getString("payment_status")
});
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // ❌ Cancel booking
    void cancelBooking() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a booking first!");
            return;
        }

        int bookingId = (int) model.getValueAt(selectedRow, 0);
        int flightId = (int) model.getValueAt(selectedRow, 1);
        int seatsBooked = (int) model.getValueAt(selectedRow, 3);

        try {
            Connection con = DBConnection.getConnection();

            // 🔹 Delete booking
            String deleteQuery = "DELETE FROM bookings WHERE booking_id = ?";
            PreparedStatement ps1 = con.prepareStatement(deleteQuery);
            ps1.setInt(1, bookingId);
            ps1.executeUpdate();

            // 🔹 Restore seats
            String updateQuery = "UPDATE flights SET seats = seats + ? WHERE flight_id = ?";
            PreparedStatement ps2 = con.prepareStatement(updateQuery);
            ps2.setInt(1, seatsBooked);
            ps2.setInt(2, flightId);
            ps2.executeUpdate();

            JOptionPane.showMessageDialog(this, "Booking Cancelled!");

            loadBookings(); // refresh

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}