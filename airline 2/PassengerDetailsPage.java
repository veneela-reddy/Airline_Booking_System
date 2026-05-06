package airline;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class PassengerDetailsPage extends JFrame {

    int flightId, seats;

    JPanel passengerPanel;

    // 🔹 Store fields
    ArrayList<JTextField> nameFields = new ArrayList<>();
    ArrayList<JTextField> ageFields = new ArrayList<>();
    ArrayList<JComboBox<String>> genderBoxes = new ArrayList<>();
    ArrayList<JComboBox<String>> foodBoxes = new ArrayList<>();
    ArrayList<JComboBox<String>> drinkBoxes = new ArrayList<>();

    final int PRICE_PER_SEAT = 3500;

    public PassengerDetailsPage(int flightId, int seats) {

        this.flightId = flightId;
        this.seats = seats;

        setTitle("Passenger Details");
        setSize(600, 550);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Enter Passenger Details ✈", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        passengerPanel = new JPanel();
        passengerPanel.setLayout(new BoxLayout(passengerPanel, BoxLayout.Y_AXIS));

        add(new JScrollPane(passengerPanel), BorderLayout.CENTER);

        generatePassengerFields();

        JButton nextBtn = new JButton("Proceed to Summary");
        nextBtn.setBackground(new Color(0, 123, 255));
        nextBtn.setForeground(Color.WHITE);

        nextBtn.addActionListener(e -> goToSummary());

        add(nextBtn, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // 🔥 Generate dynamic fields
    void generatePassengerFields() {

        for (int i = 0; i < seats; i++) {

            JPanel row = new JPanel(new GridLayout(5, 2, 10, 10));
            row.setBorder(BorderFactory.createTitledBorder("Passenger " + (i + 1)));

            JTextField nameField = new JTextField();
            JTextField ageField = new JTextField();

            JComboBox<String> genderBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});
            JComboBox<String> foodBox = new JComboBox<>(new String[]{"None", "Veg (₹200)", "Non-Veg (₹300)"});
            JComboBox<String> drinkBox = new JComboBox<>(new String[]{"None", "Juice (₹100)", "Tea (₹50)", "Coffee (₹80)"});

            nameFields.add(nameField);
            ageFields.add(ageField);
            genderBoxes.add(genderBox);
            foodBoxes.add(foodBox);
            drinkBoxes.add(drinkBox);

            row.add(new JLabel("Name:"));
            row.add(nameField);

            row.add(new JLabel("Age:"));
            row.add(ageField);

            row.add(new JLabel("Gender:"));
            row.add(genderBox);

            row.add(new JLabel("Food:"));
            row.add(foodBox);

            row.add(new JLabel("Drink:"));
            row.add(drinkBox);

            passengerPanel.add(row);
        }
    }

    // 💳 Move to Summary
    void goToSummary() {

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> ages = new ArrayList<>();
        ArrayList<String> genders = new ArrayList<>();
        ArrayList<String> foods = new ArrayList<>();
        ArrayList<String> drinks = new ArrayList<>();

        int foodTotal = 0;
        int drinkTotal = 0;

        for (int i = 0; i < seats; i++) {

            String name = nameFields.get(i).getText();
            String ageText = ageFields.get(i).getText();

            if (name.isEmpty() || ageText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all passenger details!");
                return;
            }

            int age;
            try {
                age = Integer.parseInt(ageText);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Invalid age!");
                return;
            }

            String gender = (String) genderBoxes.get(i).getSelectedItem();
            String food = (String) foodBoxes.get(i).getSelectedItem();
            String drink = (String) drinkBoxes.get(i).getSelectedItem();

            names.add(name);
            ages.add(age);
            genders.add(gender);
            foods.add(food);
            drinks.add(drink);

            // 🔹 Food price
            if (food.contains("Veg")) foodTotal += 200;
            else if (food.contains("Non-Veg")) foodTotal += 300;

            // 🔹 Drink price
            if (drink.contains("Juice")) drinkTotal += 100;
            else if (drink.contains("Tea")) drinkTotal += 50;
            else if (drink.contains("Coffee")) drinkTotal += 80;
        }

        int ticketTotal = seats * PRICE_PER_SEAT;
        int grandTotal = ticketTotal + foodTotal + drinkTotal;

        // 🚀 Go to Summary
        new SummaryPage(flightId, names, ages, genders, foods, drinks,
                seats, ticketTotal, (foodTotal + drinkTotal), grandTotal);

        dispose();
    }
}