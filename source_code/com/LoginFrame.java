package com;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginFrame extends JFrame {
    private final JTextField username = new JTextField(18);
    private final JPasswordField password = new JPasswordField(18);

    public LoginFrame() {
        setTitle("MediSync - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(380, 240);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(7, 7, 7, 7);
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        panel.add(new JLabel("MediSync Clinic Management"), c);
        c.gridwidth = 1; c.gridy++;
        panel.add(new JLabel("Username:"), c);
        c.gridx = 1; panel.add(username, c);
        c.gridx = 0; c.gridy++;
        panel.add(new JLabel("Password:"), c);
        c.gridx = 1; panel.add(password, c);
        JButton login = new JButton("Login");
        c.gridx = 0; c.gridy++; c.gridwidth = 2;
        panel.add(login, c);
        login.addActionListener(e -> authenticate());
        getRootPane().setDefaultButton(login);
        add(panel);
    }

    private void authenticate() {
        String sql = "SELECT user_id, full_name, role FROM users WHERE username=? AND password=?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username.getText().trim());
            ps.setString(2, new String(password.getPassword()));
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    dispose();
                    new DashboardFrame(rs.getString("full_name"), rs.getString("role")).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid username or password.",
                            "Login failed", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Could not connect to the database. Check XAMPP and DB.java settings.\\n" + ex.getMessage(),
                    "Database error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
