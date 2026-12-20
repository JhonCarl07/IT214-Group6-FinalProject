package com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class CrudPanel extends JPanel {

    private final CrudConfig config;
    private final DefaultTableModel model = new DefaultTableModel();
    private final JTable table = new JTable(model);
    private final JComponent[] fields;
    private final JTextField search = new JTextField(18);

    public CrudPanel(CrudConfig config) {
        this.config = config;
        this.fields = new JComponent[config.columns.length];

        setLayout(new BorderLayout(0, 18));
        setBackground(Theme.BG);
        setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        // ---- Header: title + search toolbar ----
        JLabel title = new JLabel(config.title);
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.TEXT);

        Theme.field(search);
        search.setPreferredSize(new Dimension(200, 40));
        JButton find = Theme.primary("Search");
        JButton refresh = Theme.outline("Refresh");

        JPanel toolbar = Theme.card(new GridBagLayout());
        GridBagConstraints t = new GridBagConstraints();
        t.fill = GridBagConstraints.HORIZONTAL;
        t.gridx = 0; t.weightx = 1; t.insets = new Insets(0, 0, 0, 10);
        toolbar.add(search, t);
        t.gridx = 1; t.weightx = 0;
        toolbar.add(find, t);
        t.gridx = 2; t.insets = new Insets(0, 0, 0, 0);
        toolbar.add(refresh, t);

        JPanel head = new JPanel(new BorderLayout(0, 14));
        head.setOpaque(false);
        head.add(title, BorderLayout.NORTH);
        head.add(toolbar, BorderLayout.CENTER);
        add(head, BorderLayout.NORTH);

        // ---- Table ----
        model.addColumn("ID");
        for (String label : config.labels) {
            model.addColumn(label);
        }

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);
        Theme.table(table);

        if (config == CrudConfig.PATIENTS) {
            table.getColumnModel().getColumn(0).setPreferredWidth(70);
            table.getColumnModel().getColumn(1).setPreferredWidth(130);
            table.getColumnModel().getColumn(2).setPreferredWidth(130);
            table.getColumnModel().getColumn(3).setPreferredWidth(120);
            table.getColumnModel().getColumn(4).setPreferredWidth(120);
            table.getColumnModel().getColumn(5).setPreferredWidth(130);
            table.getColumnModel().getColumn(6).setPreferredWidth(300);
        } else if (config == CrudConfig.APPOINTMENTS) {
            table.getColumnModel().getColumn(0).setPreferredWidth(80);
            table.getColumnModel().getColumn(1).setPreferredWidth(90);
            table.getColumnModel().getColumn(2).setPreferredWidth(90);
            table.getColumnModel().getColumn(3).setPreferredWidth(120);
            table.getColumnModel().getColumn(4).setPreferredWidth(120);
            table.getColumnModel().getColumn(5).setPreferredWidth(350);
            table.getColumnModel().getColumn(6).setPreferredWidth(120);
        } else if (config == CrudConfig.CONSULTATIONS) {
            table.getColumnModel().getColumn(0).setPreferredWidth(90);
            table.getColumnModel().getColumn(1).setPreferredWidth(90);
            table.getColumnModel().getColumn(2).setPreferredWidth(170);
            table.getColumnModel().getColumn(3).setPreferredWidth(190);
            table.getColumnModel().getColumn(4).setPreferredWidth(400);
            table.getColumnModel().getColumn(5).setPreferredWidth(160);
        }

        // Keep ID columns narrow
        javax.swing.table.TableColumn idCol = table.getColumnModel().getColumn(0);
        idCol.setMinWidth(40);
        idCol.setPreferredWidth(50);
        idCol.setMaxWidth(60);

        if (config == CrudConfig.APPOINTMENTS) {
            for (int i = 1; i <= 2; i++) {          // Patient ID, Doctor ID
                javax.swing.table.TableColumn tc = table.getColumnModel().getColumn(i);
                tc.setMinWidth(60);
                tc.setPreferredWidth(90);
                tc.setMaxWidth(110);
            }
        } else if (config == CrudConfig.CONSULTATIONS) {
            javax.swing.table.TableColumn tc = table.getColumnModel().getColumn(1);  // Appointment ID
            tc.setMinWidth(60);
            tc.setPreferredWidth(110);
            tc.setMaxWidth(130);
        }

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        scroll.getViewport().setBackground(Color.WHITE);
        add(scroll, BorderLayout.CENTER);

        // ---- Form card: labels above inputs, two columns ----
        JPanel form = Theme.card(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;
        c.weightx = 1;

        for (int i = 0; i < fields.length; i++) {
            int col = i % 2;
            int row = (i / 2) * 2;
            int left = col == 0 ? 0 : 12;
            int right = col == 0 ? 12 : 0;

            JLabel label = new JLabel(config.labels[i]);
            label.setFont(Theme.LABEL);
            label.setForeground(Theme.MUTED);

            if (config == CrudConfig.PATIENTS && i == 3) {
                fields[i] = new JComboBox<>(new String[]{"Male", "Female"});
            } else if (config == CrudConfig.APPOINTMENTS && i == 5) {
                fields[i] = new JComboBox<>(new String[]{"Pending", "Confirmed", "Completed", "Cancelled"});
            } else {
                fields[i] = new JTextField();
            }
            Theme.field(fields[i]);
            fields[i].setPreferredSize(new Dimension(220, 40));

            c.gridwidth = 1;
            c.gridx = col;
            c.gridy = row;
            c.insets = new Insets(0, left, 4, right);
            form.add(label, c);

            c.gridy = row + 1;
            c.insets = new Insets(0, left, 14, right);
            form.add(fields[i], c);
        }

        JButton addBtn = Theme.primary("Add");
        JButton update = Theme.navy("Update selected");
        JButton delete = Theme.danger("Delete selected");

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        actions.setOpaque(false);
        actions.add(addBtn);
        actions.add(Box.createHorizontalStrut(10));
        actions.add(update);
        actions.add(Box.createHorizontalStrut(10));
        actions.add(delete);

        c.gridx = 0;
        c.gridy = ((fields.length + 1) / 2) * 2;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.NONE;
        c.insets = new Insets(4, 0, 0, 0);
        form.add(actions, c);

        add(form, BorderLayout.SOUTH);

        // ---- Behaviour (unchanged) ----
        find.addActionListener(e -> load(search.getText().trim()));

        refresh.addActionListener(e -> {
            search.setText("");
            load("");
        });

        addBtn.addActionListener(e -> insert());
        update.addActionListener(e -> updateSelected());
        delete.addActionListener(e -> deleteSelected());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                fillFromSelection();
            }
        });

        load("");
    }

    private String getFieldValue(int index) {
        if (fields[index] instanceof JComboBox) {
            return String.valueOf(
                    ((JComboBox<?>) fields[index]).getSelectedItem()
            ).trim();
        }

        return ((JTextField) fields[index]).getText().trim();
    }

    private void setFieldValue(int index, String value) {
        if (fields[index] instanceof JComboBox) {
            ((JComboBox<?>) fields[index]).setSelectedItem(value);
        } else {
            ((JTextField) fields[index]).setText(value);
        }
    }

    private void load(String term) {
        model.setRowCount(0);

        StringBuilder sql = new StringBuilder("SELECT ")
                .append(config.idColumn);

        for (String col : config.columns) {
            sql.append(", ").append(col);
        }

        sql.append(" FROM ").append(config.table);

        List<String> searchable = new ArrayList<>();

        for (String col : config.searchColumns) {
            searchable.add(col);
        }

        if (!term.isEmpty() && !searchable.isEmpty()) {
            sql.append(" WHERE ");

            for (int i = 0; i < searchable.size(); i++) {
                if (i > 0) sql.append(" OR ");

                sql.append("CAST(")
                        .append(searchable.get(i))
                        .append(" AS CHAR) LIKE ?");
            }
        }

        sql.append(" ORDER BY ").append(config.idColumn).append(" DESC");

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {

            if (!term.isEmpty()) {
                for (int i = 1; i <= searchable.size(); i++) {
                    ps.setString(i, "%" + term + "%");
                }
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Object[] row = new Object[config.columns.length + 1];

                    row[0] = rs.getObject(config.idColumn);

                    for (int i = 0; i < config.columns.length; i++) {
                        row[i + 1] = rs.getObject(config.columns[i]);
                    }

                    model.addRow(row);
                }
            }

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    private void insert() {
        if (!validateRequired()) return;

        StringBuilder sql = new StringBuilder("INSERT INTO ")
                .append(config.table).append(" (");

        for (int i = 0; i < config.columns.length; i++) {
            if (i > 0) sql.append(",");
            sql.append(config.columns[i]);
        }

        sql.append(") VALUES (");

        for (int i = 0; i < config.columns.length; i++) {
            if (i > 0) sql.append(",");
            sql.append("?");
        }

        sql.append(")");

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {

            bindFields(ps, 1);
            ps.executeUpdate();

            clearFields();
            load(search.getText().trim());

            JOptionPane.showMessageDialog(this, "Record added successfully.");

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    private void updateSelected() {
        int row = table.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a record first.");
            return;
        }

        if (!validateRequired()) return;

        StringBuilder sql = new StringBuilder("UPDATE ")
                .append(config.table).append(" SET ");

        for (int i = 0; i < config.columns.length; i++) {
            if (i > 0) sql.append(",");
            sql.append(config.columns[i]).append("=?");
        }

        sql.append(" WHERE ").append(config.idColumn).append("=?");

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {

            bindFields(ps, 1);
            ps.setObject(config.columns.length + 1, model.getValueAt(row, 0));

            ps.executeUpdate();

            clearFields();
            load(search.getText().trim());

            JOptionPane.showMessageDialog(this, "Record updated successfully.");

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a record first.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(
                this,
                "Delete the selected record?",
                "Confirm deletion",
                JOptionPane.YES_NO_OPTION
        );

        if (answer != JOptionPane.YES_OPTION) return;

        String sql = "DELETE FROM " + config.table
                + " WHERE " + config.idColumn + "=?";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setObject(1, model.getValueAt(row, 0));
            ps.executeUpdate();

            clearFields();
            load(search.getText().trim());

            JOptionPane.showMessageDialog(this, "Record deleted successfully.");

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    private void bindFields(PreparedStatement ps, int start)
            throws SQLException {

        for (int i = 0; i < fields.length; i++) {
            String value = getFieldValue(i);
            ps.setString(start + i, value.isEmpty() ? null : value);
        }
    }

    private boolean validateRequired() {

        int requiredCount;

        if (config == CrudConfig.PATIENTS) {
            requiredCount = 2;
        } else if (config == CrudConfig.DOCTORS) {
            requiredCount = 3;
        } else {
            requiredCount = config.columns.length;
        }

        for (int i = 0; i < requiredCount; i++) {
            if (getFieldValue(i).isEmpty()) {
                showValidationError(config.labels[i] + " is required.");
                fields[i].requestFocusInWindow();
                return false;
            }
        }

        if (config == CrudConfig.PATIENTS) {

            if (!getFieldValue(0).matches("[\\p{L} .'-]+")) {
                showValidationError("First name must contain letters only.");
                fields[0].requestFocusInWindow();
                return false;
            }

            if (!getFieldValue(1).matches("[\\p{L} .'-]+")) {
                showValidationError("Last name must contain letters only.");
                fields[1].requestFocusInWindow();
                return false;
            }

            if (!isValidDate(getFieldValue(2))) {
                showValidationError("Birth date must use YYYY-MM-DD format.");
                fields[2].requestFocusInWindow();
                return false;
            }

            if (!getFieldValue(4).matches("09\\d{9}")) {
                showValidationError("Contact number must contain exactly 11 digits and start with 09.");
                fields[4].requestFocusInWindow();
                return false;
            }
        }

        if (config == CrudConfig.DOCTORS) {

            if (!getFieldValue(0).matches("[\\p{L} .'-]+")
                    || !getFieldValue(1).matches("[\\p{L} .'-]+")) {
                showValidationError("Doctor names must contain letters only.");
                return false;
            }

            if (!getFieldValue(3).isEmpty()
                    && !getFieldValue(3).matches("09\\d{9}")) {
                showValidationError("Contact number must contain exactly 11 digits and start with 09.");
                fields[3].requestFocusInWindow();
                return false;
            }

            if (!getFieldValue(4).isEmpty()
                    && !getFieldValue(4).matches(
                    "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                showValidationError("Enter a valid email address.");
                fields[4].requestFocusInWindow();
                return false;
            }
        }

        if (config == CrudConfig.APPOINTMENTS) {

            if (!isPositiveNumber(getFieldValue(0))
                    || !isPositiveNumber(getFieldValue(1))) {
                showValidationError("Patient ID and Doctor ID must be valid numbers.");
                return false;
            }

            if (!isValidDate(getFieldValue(2))) {
                showValidationError("Appointment date must use YYYY-MM-DD format.");
                fields[2].requestFocusInWindow();
                return false;
            }

            if (!isValidTime(getFieldValue(3))) {
                showValidationError("Appointment time must use HH:MM:SS format.");
                fields[3].requestFocusInWindow();
                return false;
            }
        }

        if (config == CrudConfig.CONSULTATIONS) {

            if (!isPositiveNumber(getFieldValue(0))) {
                showValidationError("Appointment ID must be a valid number.");
                fields[0].requestFocusInWindow();
                return false;
            }

            if (!isValidDate(getFieldValue(4))) {
                showValidationError("Consultation date must use YYYY-MM-DD format.");
                fields[4].requestFocusInWindow();
                return false;
            }
        }

        return true;
    }

    private boolean isPositiveNumber(String value) {
        try {
            return Integer.parseInt(value) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isValidDate(String value) {
        try {
            LocalDate.parse(value);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isValidTime(String value) {
        try {
            LocalTime.parse(value);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private void showValidationError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Invalid Input",
                JOptionPane.WARNING_MESSAGE
        );
    }

    private void fillFromSelection() {
        int row = table.getSelectedRow();

        for (int i = 0; i < fields.length; i++) {
            Object value = model.getValueAt(row, i + 1);
            setFieldValue(i, value == null ? "" : value.toString());
        }
    }

    private void clearFields() {
        for (int i = 0; i < fields.length; i++) {
            if (fields[i] instanceof JComboBox) {
                ((JComboBox<?>) fields[i]).setSelectedIndex(0);
            } else {
                ((JTextField) fields[i]).setText("");
            }
        }
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Database error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

