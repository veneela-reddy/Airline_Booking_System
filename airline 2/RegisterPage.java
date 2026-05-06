package airline;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.*;

public class RegisterPage extends JFrame {

    JTextField nameField, emailField;
    JPasswordField passwordField;

    public RegisterPage() {

        setTitle("Create Account");
        setSize(400, 550);
        setLayout(new BorderLayout());

        // 🔹 Main Panel
        JPanel panel = new JPanel();
        panel.setBackground(new Color(30, 30, 60)); // same as login
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // 🔹 Title
        JLabel title = new JLabel("Create Account ✈");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 🔹 Name
        JLabel nameLabel = new JLabel("Name");
        nameLabel.setForeground(Color.WHITE);
        nameField = new JTextField();
        styleField(nameField);

        // 🔹 Email
        JLabel emailLabel = new JLabel("Email");
        emailLabel.setForeground(Color.WHITE);
        emailField = new JTextField();
        styleField(emailField);

        // 🔹 Password
        JLabel passLabel = new JLabel("Password");
        passLabel.setForeground(Color.WHITE);
        passwordField = new JPasswordField();
        styleField(passwordField);

        // 🔹 Buttons
        JButton registerBtn = createButton("Register", new Color(40, 167, 69));
        JButton loginBtn = createButton("Back to Login", new Color(0, 123, 255));

        // 🔹 Actions
        registerBtn.addActionListener(e -> registerUser());

        loginBtn.addActionListener(e -> {
            dispose();
            new LoginPage();
        });

        // 🔹 Layout
        panel.add(Box.createVerticalStrut(30));
        panel.add(title);
        panel.add(Box.createVerticalStrut(30));

        panel.add(nameLabel);
        panel.add(nameField);

        panel.add(Box.createVerticalStrut(15));

        panel.add(emailLabel);
        panel.add(emailField);

        panel.add(Box.createVerticalStrut(15));

        panel.add(passLabel);
        panel.add(passwordField);

        panel.add(Box.createVerticalStrut(25));

        panel.add(registerBtn);
        panel.add(Box.createVerticalStrut(15));
        panel.add(loginBtn);

        add(panel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // 🔥 Styled input field
    void styleField(JTextField field) {
        field.setMaximumSize(new Dimension(250, 35));
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    // 🔥 Styled button
    JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(250, 40));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        return btn;
    }

    // 📝 Register logic
    void registerUser() {

        if (nameField.getText().isEmpty() ||
            emailField.getText().isEmpty() ||
            passwordField.getPassword().length == 0) {

            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, nameField.getText());
            ps.setString(2, emailField.getText());
            ps.setString(3, new String(passwordField.getPassword()));

            int result = ps.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Registration Successful!");
                dispose();
                new LoginPage();
            } else {
                JOptionPane.showMessageDialog(this, "Registration Failed!");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}