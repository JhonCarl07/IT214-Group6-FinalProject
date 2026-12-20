package com;

import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class ReportsPanel extends JPanel {
    private static final String[] QUERIES = {
        "SELECT COUNT(*) FROM patients",
        "SELECT COUNT(*) FROM doctors",
        "SELECT COUNT(*) FROM appointments",
        "SELECT COUNT(*) FROM consultation_records"
    };
    private static final String[] LABELS = {"Total Patients", "Total Doctors", "Total Appointments", "Consultation Records"};
    private static final Color[] ACCENTS = {
        new Color(0x2563EB), new Color(0x0F766E), new Color(0xD97706), new Color(0x7C3AED)
    };

    private final JLabel[] values = new JLabel[4];
    private final JLabel status = new JLabel(" ");

    public ReportsPanel() {
        setLayout(new BorderLayout(0, 20));
        setBackground(Theme.BG);
        setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        JLabel title = new JLabel("Summary Report");
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.TEXT);
        JLabel sub = new JLabel("Clinic records overview");
        sub.setFont(Theme.BODY);
        sub.setForeground(Theme.MUTED);

        JPanel titles = new JPanel(new GridLayout(2, 1, 0, 2));
        titles.setOpaque(false);
        titles.add(title);
        titles.add(sub);

        JButton refresh = Theme.outline("Refresh summary");
        refresh.addActionListener(e -> refresh());

        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);
        head.add(titles, BorderLayout.WEST);
        head.add(refresh, BorderLayout.EAST);
        add(head, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2, 2, 20, 20));
        grid.setOpaque(false);
        for (int i = 0; i < 4; i++) {
            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Theme.BORDER),
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createMatteBorder(0, 6, 0, 0, ACCENTS[i]),
                            BorderFactory.createEmptyBorder(22, 24, 22, 24))));
            JLabel l = new JLabel(LABELS[i]);
            l.setFont(Theme.BOLD);
            l.setForeground(Theme.MUTED);
            values[i] = new JLabel("-");
            values[i].setFont(Theme.font(Font.BOLD, 56));
            values[i].setForeground(Theme.NAVY);
            card.add(l, BorderLayout.NORTH);
            card.add(values[i], BorderLayout.CENTER);
            grid.add(card);
        }
        add(grid, BorderLayout.CENTER);

        status.setFont(Theme.BODY);
        status.setForeground(Theme.DANGER);
        add(status, BorderLayout.SOUTH);

        refresh();
    }

    public void refresh() {
        status.setText(" ");
        try (Connection con = DB.getConnection()) {
            for (int i = 0; i < QUERIES.length; i++) {
                try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(QUERIES[i])) {
                    rs.next();
                    values[i].setText(String.valueOf(rs.getInt(1)));
                }
            }
        } catch (SQLException ex) {
            for (JLabel v : values) v.setText("-");
            status.setText("Unable to load report: " + ex.getMessage());
        }
    }
}