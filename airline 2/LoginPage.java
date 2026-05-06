package airline;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginPage extends JFrame {

    JTextField emailField;
    JPasswordField passwordField;

    public LoginPage() {

        setTitle("Airline Login");
        setSize(400, 500);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(30, 30, 60));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // 🔹 LOGO
        ImageIcon icon = new ImageIcon(getClass().getResource("/airline/logo.png"));
Image img = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
JLabel logoLabel = new JLabel(new ImageIcon(img));

        // 🔹 TITLE
        JLabel title = new JLabel("Welcome Back ");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 🔹 EMAIL
        JLabel emailLabel = new JLabel("Email");
        emailLabel.setForeground(Color.WHITE);
        emailField = new JTextField();
        styleField(emailField);

        // 🔹 PASSWORD
        JLabel passLabel = new JLabel("Password");
        passLabel.setForeground(Color.WHITE);
        passwordField = new JPasswordField();
        styleField(passwordField);

        // 🔹 BUTTONS
        JButton loginBtn = createButton("Login", new Color(0, 123, 255));
        JButton registerBtn = createButton("Create Account", new Color(40, 167, 69));

        loginBtn.addActionListener(e -> loginUser());

        registerBtn.addActionListener(e -> {
            dispose();
            new RegisterPage();
        });

        // 🔹 LAYOUT
        panel.add(Box.createVerticalStrut(20));
        panel.add(logoLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(title);
        panel.add(Box.createVerticalStrut(30));

        panel.add(emailLabel);
        panel.add(emailField);
        panel.add(Box.createVerticalStrut(20));

        panel.add(passLabel);
        panel.add(passwordField);
        panel.add(Box.createVerticalStrut(30));

        panel.add(loginBtn);
        panel.add(Box.createVerticalStrut(15));
        panel.add(registerBtn);

        add(panel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    void styleField(JTextField field) {
        field.setMaximumSize(new Dimension(250, 35));
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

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

    void loginUser() {

        if (emailField.getText().isEmpty() || passwordField.getPassword().length == 0) {
            JOptionPane.showMessageDialog(this, "Please enter all fields!");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, emailField.getText());
            ps.setString(2, new String(passwordField.getPassword()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                dispose();
                new DashboardPage();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials!");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}