package com;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ReportsPanel extends JPanel {
    private final JTextArea output = new JTextArea();

    public ReportsPanel() {
        setLayout(new BorderLayout(8,8));
        JButton refresh = new JButton("Refresh summary");
        output.setEditable(false);
        add(refresh, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.CENTER);
        refresh.addActionListener(e -> loadReport());
        loadReport();
    }

    private void loadReport() {
        String[] queries = {
            "SELECT COUNT(*) FROM patients",
            "SELECT COUNT(*) FROM doctors",
            "SELECT COUNT(*) FROM appointments",
            "SELECT COUNT(*) FROM consultation_records"
        };
        String[] labels = {"Patients", "Doctors", "Appointments", "Consultation records"};
        StringBuilder report = new StringBuilder("MEDISYNC SUMMARY REPORT\\n\\n");
        try (Connection con = DB.getConnection()) {
            for (int i=0; i<queries.length; i++) {
                try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(queries[i])) {
                    rs.next(); report.append(labels[i]).append(": ").append(rs.getInt(1)).append('\\n');
                }
            }
            output.setText(report.toString());
        } catch (SQLException ex) {
            output.setText("Unable to load report: " + ex.getMessage());
        }
    }
}
