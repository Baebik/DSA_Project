package view;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/** Colours, fonts and the styled parts shared by all the screens. */
class UiStyle {

    static final Color SIDEBAR = new Color(9, 52, 58);
    static final Color SIDEBAR_END = new Color(22, 132, 92); // bottom of the sidebar
    static final Color ACCENT = new Color(15, 118, 100);
    static final Color BACKGROUND = new Color(237, 246, 243); // screen background
    static final Color BORDER = new Color(229, 231, 235);
    static final Color SOFT = new Color(249, 250, 251);
    static final Color TEXT = new Color(31, 41, 55);
    static final Color MUTED = new Color(107, 114, 128);
    static final Color RED = new Color(196, 52, 52);
    static final Color AMBER = new Color(184, 116, 0);
    static final Color GREEN = new Color(34, 134, 76);

    // Fixed values for the drop-down menus.
    static final String[] STATUSES = {"In Stock", "Expiring Soon", "Pulled", "Refunded", "Disposed"};
    static final String[] RECALL_REASONS =
            {"None", "Expired", "Damaged", "Manufacturer Recall", "Wrong Supply"};

    static Font font(int style, int size) {
        return new Font("Segoe UI", style, size);
    }

    static JLabel label(String text, int style, int size, Color colour) {
        JLabel label = new JLabel(text);
        label.setFont(font(style, size));
        label.setForeground(colour);
        return label;
    }

    static Graphics2D smooth(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        return g2;
    }

    // ----- Buttons -----

    static JButton button(String text) {
        return styleButton(text, ACCENT, Color.WHITE);
    }

    static JButton outlineButton(String text) {
        return styleButton(text, Color.WHITE, TEXT);
    }

    private static JButton styleButton(String text, Color background, Color foreground) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = smooth(g);
                boolean white = Color.WHITE.equals(getBackground());
                Color fill = getBackground();
                if (getModel().isRollover()) {
                    fill = white ? SOFT : ACCENT.darker();
                }
                g2.setColor(fill);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                if (white) {
                    g2.setColor(BORDER);
                    g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setFont(font(Font.BOLD, 13));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    // ----- Inputs -----

    private static Border roundedBorder() {
        Border line = new AbstractBorder() {
            @Override
            public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
                Graphics2D g2 = smooth(g);
                g2.setColor(new Color(209, 213, 219));
                g2.drawRoundRect(x, y, w - 1, h - 1, 10, 10);
                g2.dispose();
            }
        };
        return BorderFactory.createCompoundBorder(line, BorderFactory.createEmptyBorder(4, 8, 4, 8));
    }

    static JTextField textField(int columns) {
        JTextField field = new JTextField(columns);
        field.setFont(font(Font.PLAIN, 13));
        field.setBorder(roundedBorder());
        field.setPreferredSize(new Dimension(field.getPreferredSize().width, 36));
        return field;
    }

    static JComboBox<String> combo(String... items) {
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton arrow = new JButton() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2 = smooth(g);
                        g2.setColor(Color.WHITE);
                        g2.fillRect(0, 0, getWidth(), getHeight());
                        g2.setColor(MUTED);
                        g2.setStroke(new BasicStroke(1.6f));
                        int x = getWidth() / 2;
                        int y = getHeight() / 2;
                        g2.drawLine(x - 4, y - 2, x, y + 2);
                        g2.drawLine(x, y + 2, x + 4, y - 2);
                        g2.dispose();
                    }
                };
                arrow.setBorder(BorderFactory.createEmptyBorder());
                return arrow;
            }

            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle r, boolean focused) {
                g.setColor(Color.WHITE);
                g.fillRect(r.x, r.y, r.width, r.height);
            }
        });
        combo.setFont(font(Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
        combo.setBorder(roundedBorder());
        combo.setPreferredSize(new Dimension(combo.getPreferredSize().width + 36, 36));
        return combo;
    }

    // ----- Layout -----

    /** The white background that every screen starts with. */
    static JPanel page() {
        JPanel page = new JPanel(new BorderLayout(0, 16));
        page.setBackground(BACKGROUND);
        page.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        return page;
    }

    /** A caption above an input. */
    static JPanel field(String caption, JComponent input) {
        JPanel field = new JPanel(new BorderLayout(0, 5));
        field.setOpaque(false);
        field.add(label(caption, Font.BOLD, 12, MUTED), BorderLayout.NORTH);
        field.add(input, BorderLayout.CENTER);
        return field;
    }

    /** Components placed side by side. */
    static JPanel row(Component... items) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        row.setOpaque(false);
        for (Component item : items) {
            row.add(item);
            row.add(Box.createHorizontalStrut(12));
        }
        return row;
    }

    /** A white panel with rounded corners and a thin border. */
    static JPanel card() {
        JPanel card = new JPanel(new BorderLayout(0, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = smooth(g);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.setColor(BORDER);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        return card;
    }

    /** A table inside a card, with an optional heading. */
    static JPanel tableCard(String title, JTable table) {
        JPanel card = card();
        if (title != null) {
            card.add(label(title, Font.BOLD, 15, TEXT), BorderLayout.NORTH);
        }
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Color.WHITE);
        card.add(scroll, BorderLayout.CENTER);
        return card;
    }

    /** An empty table that shows a message until it has rows. */
    static JTable table(String emptyText, String... columns) {
        JTable table = new JTable(new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        }) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getRowCount() == 0) {
                    Graphics2D g2 = smooth(g);
                    g2.setFont(font(Font.PLAIN, 13));
                    g2.setColor(MUTED);
                    int width = g2.getFontMetrics().stringWidth(emptyText);
                    g2.drawString(emptyText, (getWidth() - width) / 2, getHeight() / 2);
                    g2.dispose();
                }
            }
        };
        table.setFont(font(Font.PLAIN, 13));
        table.setRowHeight(32);
        table.setShowVerticalLines(false);
        table.setGridColor(BORDER);
        table.setSelectionBackground(new Color(224, 242, 239));
        table.setSelectionForeground(TEXT);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);

        table.getTableHeader().setPreferredSize(new Dimension(0, 36));
        table.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value, boolean selected,
                                                           boolean focused, int row, int column) {
                super.getTableCellRendererComponent(t, value, false, false, row, column);
                setFont(font(Font.BOLD, 12));
                setBackground(ACCENT);
                setForeground(Color.WHITE);
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                return this;
            }
        });

        // Status words are shown in red, amber or green.
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value, boolean selected,
                                                           boolean focused, int row, int column) {
                super.getTableCellRendererComponent(t, value, selected, false, row, column);
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                setForeground(statusColour(String.valueOf(value)));
                return this;
            }
        });
        return table;
    }

    static JTable batchTable(String emptyText) {
        JTable table = table(emptyText, "Batch No", "Medicine", "Category", "Qty", "Received",
                "Expiry", "Location", "Supplier", "Price", "Recall", "Status");
        int[] widths = {82, 105, 90, 40, 80, 80, 82, 76, 55, 105, 95};
        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
        return table;
    }

    static Color statusColour(String text) {
        switch (text) {
            case "Expired":
            case "Critical":
            case "Manufacturer Recall":
            case "Wrong Supply":
            case "High":
                return RED;
            case "Warning":
            case "Expiring Soon":
            case "Pending":
            case "Pulled":
                return AMBER;
            case "Safe":
            case "In Stock":
            case "Received":
            case "Refunded":
                return GREEN;
            case "Upcoming":
                return ACCENT;
            default:
                return TEXT;
        }
    }
}
