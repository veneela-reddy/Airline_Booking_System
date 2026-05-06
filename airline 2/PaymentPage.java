package airline;

import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.*;

public class PaymentPage extends JFrame {

    int flightId, seats, totalAmount;
    ArrayList<String> names;
    ArrayList<Integer> ages;
    ArrayList<String> genders;

    public PaymentPage(int flightId,
                       ArrayList<String> names,
                       ArrayList<Integer> ages,
                       ArrayList<String> genders,
                       int seats,
                       int totalAmount) {

        this.flightId = flightId;
        this.names = names;
        this.ages = ages;
        this.genders = genders;
        this.seats = seats;
        this.totalAmount = totalAmount;

        setTitle("Payment");
        setSize(400, 400);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(30, 30, 60));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Secure Payment 💳");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel amount = new JLabel("Amount: ₹" + totalAmount);
        amount.setForeground(Color.WHITE);
        amount.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton payBtn = new JButton("Pay Now");
        payBtn.setBackground(new Color(40, 167, 69));
        payBtn.setForeground(Color.WHITE);
        payBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        payBtn.addActionListener(e -> processPayment());

        panel.add(Box.createVerticalStrut(40));
        panel.add(title);
        panel.add(Box.createVerticalStrut(30));
        panel.add(amount);
        panel.add(Box.createVerticalStrut(40));
        panel.add(payBtn);

        add(panel);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void processPayment() {

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO bookings (user_id, flight_id, passenger_name, seats_booked, payment_status) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            // 🔹 Insert each passenger
            for (int i = 0; i < names.size(); i++) {

                ps.setInt(1, 1);
                ps.setInt(2, flightId);
                ps.setString(3, names.get(i));
                ps.setInt(4, 1);
                ps.setString(5, "SUCCESS");

                ps.executeUpdate();
            }

            // 🔹 Update seats
            String update = "UPDATE flights SET seats = seats - ? WHERE flight_id = ?";
            PreparedStatement ps2 = con.prepareStatement(update);

            ps2.setInt(1, seats);
            ps2.setInt(2, flightId);
            ps2.executeUpdate();

            JOptionPane.showMessageDialog(this, "Payment Successful! 🎉");

            // 🎟️ Go to Ticket Page
            new TicketPage(flightId, names, ages, genders, seats, totalAmount);

            dispose();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}