package airline;

import javax.swing.*;
import java.awt.*;

public class DashboardPage extends JFrame {

    public DashboardPage() {

        setTitle("Airline Dashboard");
        setSize(500, 400);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(30, 30, 60)); // dark blue
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Airline Reservation System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton searchBtn = createButton("Search Flights");
        JButton viewBtn = createButton("View Bookings");

        searchBtn.addActionListener(e -> new FlightSearchPage());
        viewBtn.addActionListener(e -> new ViewBookingsPage());

        panel.add(Box.createVerticalStrut(40));
        panel.add(title);
        panel.add(Box.createVerticalStrut(40));
        panel.add(searchBtn);
        panel.add(Box.createVerticalStrut(20));
        panel.add(viewBtn);

        add(panel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // 🔥 Stylish Button
    JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(70, 130, 180)); // blue
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setMaximumSize(new Dimension(200, 40));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        return btn;
    }
}