package com;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DashboardFrame extends JFrame {
    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final List<Theme.NavButton> navs = new ArrayList<>();
    private final ReportsPanel reports = new ReportsPanel();

    public DashboardFrame(String fullName, String role) {
        setTitle("MediSync - Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1180, 760);
        setMinimumSize(new Dimension(980, 640));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel side = new JPanel();
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setBackground(Theme.NAVY);
        side.setPreferredSize(new Dimension(230, 0));
        side.setBorder(BorderFactory.createEmptyBorder(24, 14, 20, 14));

        JLabel brand = new JLabel("<html>Medi<font color='#5EEAD4'>Sync</font></html>");
        brand.setFont(Theme.font(Font.BOLD, 22));
        brand.setForeground(Color.WHITE);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        brand.setBorder(BorderFactory.createEmptyBorder(0, 10, 24, 10));
        side.add(brand);

        content.setBackground(Theme.BG);
        addPage(side, "Patients", new CrudPanel(CrudConfig.PATIENTS));
        addPage(side, "Doctors", new CrudPanel(CrudConfig.DOCTORS));
        addPage(side, "Appointments", new CrudPanel(CrudConfig.APPOINTMENTS));
        addPage(side, "Consultations", new CrudPanel(CrudConfig.CONSULTATIONS));
        addPage(side, "Reports", reports);

        side.add(Box.createVerticalGlue());

        JLabel user = new JLabel("<html>" + fullName + "<br><font color='#94A3B8'>" + role + "</font></html>");
        user.setFont(Theme.font(Font.PLAIN, 13));
        user.setForeground(Color.WHITE);
        user.setAlignmentX(Component.LEFT_ALIGNMENT);
        user.setBorder(BorderFactory.createEmptyBorder(0, 14, 12, 14));
        side.add(user);

        Theme.NavButton logout = new Theme.NavButton("Log out");
        logout.addActionListener(e -> { dispose(); new LoginFrame().setVisible(true); });
        side.add(logout);

        add(side, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);
        showPage("Patients");
    }

    private void addPage(JPanel side, String name, JComponent page) {
        content.add(page, name);
        Theme.NavButton b = new Theme.NavButton(name);
        b.putClientProperty("page", name);
        b.addActionListener(e -> showPage(name));
        navs.add(b);
        side.add(b);
        side.add(Box.createVerticalStrut(4));
    }

    private void showPage(String name) {
        cards.show(content, name);
        for (Theme.NavButton b : navs) b.setSelectedNav(name.equals(b.getClientProperty("page")));
        if ("Reports".equals(name)) reports.refresh();
    }
}