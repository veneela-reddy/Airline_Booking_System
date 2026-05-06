package airline;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class SummaryPage extends JFrame {

    int flightId, seats;
    ArrayList<String> names;
    ArrayList<Integer> ages;
    ArrayList<String> genders;
    ArrayList<String> foods;
    ArrayList<String> drinks;

    int ticketTotal, extraCost, grandTotal;

    public SummaryPage(int flightId,
                       ArrayList<String> names,
                       ArrayList<Integer> ages,
                       ArrayList<String> genders,
                       ArrayList<String> foods,
                       ArrayList<String> drinks,
                       int seats,
                       int ticketTotal,
                       int extraCost,
                       int grandTotal) {

        this.flightId = flightId;
        this.names = names;
        this.ages = ages;
        this.genders = genders;
        this.foods = foods;
        this.drinks = drinks;
        this.seats = seats;
        this.ticketTotal = ticketTotal;
        this.extraCost = extraCost;
        this.grandTotal = grandTotal;

        setTitle("Booking Summary");
        setSize(550, 550);
        setLayout(new BorderLayout());

        // 🔹 Title
        JLabel title = new JLabel("Booking Summary ✈", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        // 🔹 Main Panel
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // 🔹 Passenger Details
        for (int i = 0; i < seats; i++) {

            JPanel row = new JPanel(new GridLayout(5, 1));
            row.setBorder(BorderFactory.createTitledBorder("Passenger " + (i + 1)));

            row.add(new JLabel("Name: " + names.get(i)));
            row.add(new JLabel("Age: " + ages.get(i)));
            row.add(new JLabel("Gender: " + genders.get(i)));
            row.add(new JLabel("Food: " + foods.get(i)));
            row.add(new JLabel("Drink: " + drinks.get(i)));

            panel.add(row);
        }

        panel.add(Box.createVerticalStrut(20));

        // 🔹 Cost Breakdown
        JLabel ticketLbl = new JLabel("Ticket Cost: ₹" + ticketTotal);
        JLabel extraLbl = new JLabel("Food + Drinks: ₹" + extraCost);
        JLabel totalLbl = new JLabel("Total Amount: ₹" + grandTotal);

        ticketLbl.setFont(new Font("Arial", Font.BOLD, 14));
        extraLbl.setFont(new Font("Arial", Font.BOLD, 14));
        totalLbl.setFont(new Font("Arial", Font.BOLD, 16));

        panel.add(ticketLbl);
        panel.add(extraLbl);
        panel.add(totalLbl);

        add(new JScrollPane(panel), BorderLayout.CENTER);

        // 🔹 Proceed Button
        JButton payBtn = new JButton("Proceed to Payment 💳");
        payBtn.setBackground(new Color(40, 167, 69));
        payBtn.setForeground(Color.WHITE);

        payBtn.addActionListener(e -> {
            new PaymentPage(flightId, names, ages, genders, seats, grandTotal);
            dispose();
        });

        add(payBtn, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}