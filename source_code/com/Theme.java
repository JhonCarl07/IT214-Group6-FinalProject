package com;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.*;
import java.awt.*;

/** Central place for the MediSync look: colors, fonts and styled components. */
public final class Theme {
    private Theme() {}

    public static final Color NAVY = new Color(0x0F2B46);
    public static final Color NAVY_LINE = new Color(0x29435F);
    public static final Color TEAL = new Color(0x0F766E);
    public static final Color TEAL_DARK = new Color(0x0B5F58);
    public static final Color TEAL_LIGHT = new Color(0xCCFBF1);
    public static final Color MINT = new Color(0x5EEAD4);
    public static final Color BG = new Color(0xF4F7FA);
    public static final Color BORDER = new Color(0xE2E8F0);
    public static final Color INPUT_BORDER = new Color(0xCBD5E1);
    public static final Color TEXT = new Color(0x1E293B);
    public static final Color MUTED = new Color(0x566478);
    public static final Color DANGER = new Color(0xB91C1C);
    public static final Color DANGER_DARK = new Color(0x991B1B);
    public static final Color STRIPE = new Color(0xF8FAFC);
    public static final Color SIDE_TEXT = new Color(0xCBD5E1);

    public static Font font(int style, int size) { return new Font("Segoe UI", style, size); }
    public static final Font BODY = font(Font.PLAIN, 14);
    public static final Font BOLD = font(Font.BOLD, 14);
    public static final Font LABEL = font(Font.BOLD, 12);
    public static final Font TITLE = font(Font.BOLD, 24);

    /** Rounded button; outline = white with a border, otherwise filled. */
    public static class RoundButton extends JButton {
        private final Color base, hover, line;

        RoundButton(String text, Color base, Color hover, Color fg, Color line) {
            super(text);
            this.base = base; this.hover = hover; this.line = line;
            setContentAreaFilled(false); setBorderPainted(false);
            setFocusPainted(false); setOpaque(false);
            setRolloverEnabled(true);
            setForeground(fg); setFont(BOLD);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setBorder(BorderFactory.createEmptyBorder(0, 18, 0, 18));
        }

        @Override public Dimension getPreferredSize() {
            Dimension d = super.getPreferredSize();
            return new Dimension(Math.max(d.width, 96), 40);
        }

        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getModel().isRollover() ? hover : base);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            if (line != null) {
                g2.setColor(line);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static JButton primary(String t) { return new RoundButton(t, TEAL, TEAL_DARK, Color.WHITE, null); }
    public static JButton navy(String t)    { return new RoundButton(t, NAVY, NAVY_LINE, Color.WHITE, null); }
    public static JButton danger(String t)  { return new RoundButton(t, DANGER, DANGER_DARK, Color.WHITE, null); }
    public static JButton outline(String t) { return new RoundButton(t, Color.WHITE, STRIPE, NAVY, INPUT_BORDER); }

    /** Sidebar navigation item. */
    public static class NavButton extends JButton {
        private boolean selected;

        public NavButton(String text) {
            super(text);
            setContentAreaFilled(false); setBorderPainted(false);
            setFocusPainted(false); setOpaque(false);
            setRolloverEnabled(true);
            setHorizontalAlignment(SwingConstants.LEFT);
            setForeground(SIDE_TEXT); setFont(font(Font.BOLD, 14));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setBorder(BorderFactory.createEmptyBorder(0, 14, 0, 14));
            setAlignmentX(Component.LEFT_ALIGNMENT);
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
            setPreferredSize(new Dimension(200, 42));
        }

        public void setSelectedNav(boolean s) {
            selected = s;
            setForeground(s ? Color.WHITE : SIDE_TEXT);
            repaint();
        }

        @Override protected void paintComponent(Graphics g) {
            if (selected || getModel().isRollover()) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(selected ? TEAL : NAVY_LINE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
            }
            super.paintComponent(g);
        }
    }

    public static JPanel card(LayoutManager lm) {
        JPanel p = new JPanel(lm);
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)));
        return p;
    }

    public static void field(JComponent c) {
        c.setFont(BODY);
        c.setForeground(TEXT);
        c.setBackground(Color.WHITE);
        Border line = BorderFactory.createLineBorder(INPUT_BORDER);
        if (c instanceof JComboBox) {
            c.setBorder(line);
        } else {
            c.setBorder(BorderFactory.createCompoundBorder(line, BorderFactory.createEmptyBorder(0, 10, 0, 10)));
            if (c instanceof javax.swing.text.JTextComponent) ((javax.swing.text.JTextComponent) c).setCaretColor(TEXT);
        }
    }

    public static void table(JTable t) {
        t.setFont(BODY);
        t.setForeground(TEXT);
        t.setRowHeight(40);
        t.setShowGrid(false);
        t.setIntercellSpacing(new Dimension(0, 0));
        t.setFillsViewportHeight(true);
        t.setSelectionBackground(TEAL_LIGHT);
        t.setSelectionForeground(TEXT);
        t.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel,
                                                                    boolean foc, int row, int col) {
                super.getTableCellRendererComponent(tb, v, sel, false, row, col);
                setBorder(BorderFactory.createEmptyBorder(0, 14, 0, 14));
                setForeground(TEXT);
                setBackground(sel ? TEAL_LIGHT : (row % 2 == 0 ? Color.WHITE : STRIPE));
                return this;
            }
        });
        JTableHeader h = t.getTableHeader();
        h.setReorderingAllowed(false);
        h.setPreferredSize(new Dimension(0, 42));
        h.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel,
                                                                    boolean foc, int row, int col) {
                super.getTableCellRendererComponent(tb, v, false, false, row, col);
                setOpaque(true);
                setBackground(NAVY);
                setForeground(Color.WHITE);
                setFont(font(Font.BOLD, 13));
                setHorizontalAlignment(SwingConstants.LEFT);
                setBorder(BorderFactory.createEmptyBorder(0, 14, 0, 14));
                return this;
            }
        });
    }
}