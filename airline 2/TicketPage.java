package airline;


import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class TicketPage extends JFrame {

    public TicketPage(int flightId,
                      ArrayList<String> names,
                      ArrayList<Integer> ages,
                      ArrayList<String> genders,
                      int seats,
                      int totalAmount) {

        setTitle("Boarding Pass");
        setSize(600, 500);

        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBackground(Color.WHITE);

        JLabel title = new JLabel("✈ SKYLINE AIRWAYS", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        main.add(title);
        main.add(new JLabel("Flight ID: " + flightId));
        main.add(new JLabel("Total Paid: ₹" + totalAmount));

        main.add(Box.createVerticalStrut(20));

        for (int i = 0; i < names.size(); i++) {

            JPanel card = new JPanel();
            card.setLayout(new GridLayout(4, 2));
            card.setBorder(BorderFactory.createLineBorder(Color.BLACK));

            card.add(new JLabel("Passenger: " + names.get(i)));
            card.add(new JLabel("Seat: " + (i + 1)));

            card.add(new JLabel("Age: " + ages.get(i)));
            card.add(new JLabel("Gender: " + genders.get(i)));

            card.add(new JLabel("Gate: A" + (i + 1)));
            card.add(new JLabel("Boarding: 10:30 AM"));

            main.add(card);
            main.add(Box.createVerticalStrut(10));
        }

        add(new JScrollPane(main));
        setLocationRelativeTo(null);
        setVisible(true);
    }
}