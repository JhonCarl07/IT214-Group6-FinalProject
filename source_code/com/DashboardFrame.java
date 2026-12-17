package com;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {
    public DashboardFrame(String fullName, String role) {
        setTitle("MediSync - Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel("MediSync | Welcome, " + fullName + " (" + role + ")");
        heading.setBorder(BorderFactory.createEmptyBorder(15, 18, 15, 18));
        add(heading, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Patients", new CrudPanel(CrudConfig.PATIENTS));
        tabs.addTab("Doctors", new CrudPanel(CrudConfig.DOCTORS));
        tabs.addTab("Appointments", new CrudPanel(CrudConfig.APPOINTMENTS));
        tabs.addTab("Consultations", new CrudPanel(CrudConfig.CONSULTATIONS));
        tabs.addTab("Reports", new ReportsPanel());
        add(tabs, BorderLayout.CENTER);

        JButton logout = new JButton("Log out");
        logout.addActionListener(e -> { dispose(); new LoginFrame().setVisible(true); });
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(logout);
        add(bottom, BorderLayout.SOUTH);
    }
}
