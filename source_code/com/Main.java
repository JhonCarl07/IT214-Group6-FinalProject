package com;

import java.awt.Color;
import java.awt.Font;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.plaf.FontUIResource;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                    UIManager.getCrossPlatformLookAndFeelClassName()
                );
            } catch (Exception e) {
                e.printStackTrace();
            }

            FontUIResource normalFont =
                new FontUIResource("Segoe UI", Font.PLAIN, 15);

            FontUIResource boldFont =
                new FontUIResource("Segoe UI", Font.BOLD, 15);

            FontUIResource titleFont =
                new FontUIResource("Segoe UI", Font.BOLD, 20);

            UIManager.put("Label.font", normalFont);
            UIManager.put("Button.font", boldFont);
            UIManager.put("TextField.font", normalFont);
            UIManager.put("PasswordField.font", normalFont);
            UIManager.put("TextArea.font", normalFont);
            UIManager.put("ComboBox.font", normalFont);

            UIManager.put("TabbedPane.font", boldFont);
            UIManager.put("Menu.font", normalFont);

            UIManager.put("Table.font", normalFont);
            UIManager.put("TableHeader.font", boldFont);

            UIManager.put("OptionPane.messageFont", normalFont);
            UIManager.put("OptionPane.buttonFont", boldFont);

            UIManager.put("Panel.background", Theme.BG);
            UIManager.put("OptionPane.background", Color.WHITE);
            UIManager.put("OptionPane.messageForeground", Theme.TEXT);
            UIManager.put("ScrollBar.thumb", Theme.INPUT_BORDER);

            new LoginFrame().setVisible(true);

        });
    }
}
