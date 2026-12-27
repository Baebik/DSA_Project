package view;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/** The window: sidebar on the left, header on top, one screen in the middle. */
public class Mainframe extends JFrame {

    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final JPanel menu = new JPanel(new GridLayout(0, 1, 0, 6));
    private final JLabel title = UiStyle.label("", Font.BOLD, 22, UiStyle.TEXT);
    private final JLabel subtitle = UiStyle.label("", Font.PLAIN, 13, UiStyle.MUTED);

    public Mainframe() {
        super("Hospital Pharmacy Inventory & Expiry Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 700);
        setMinimumSize(new Dimension(1040, 640));
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        main.add(createHeader(), BorderLayout.NORTH);
        main.add(content, BorderLayout.CENTER);

        add(createSidebar(), BorderLayout.WEST);
        add(main, BorderLayout.CENTER);

        addScreen("Dashboard", "Overview of pharmacy inventory", new DashboardPanel());
        addScreen("Inventory", "Manage medicine batch records", new Inventory());
        addScreen("Expiry & Recall", "Monitor expiry dates and remove recalled stock",
                new ExpiryRecall());
        addScreen("Refunds", "Money owed by suppliers", new Refund());
        addScreen("Search & Sorting", "Find and order batch records", new Search());
        ((JButton) menu.getComponent(0)).doClick();
    }

    private JPanel createHeader() {
        JPanel titles = new JPanel(new GridLayout(2, 1));
        titles.setOpaque(false);
        titles.add(title);
        titles.add(subtitle);

        String today = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy", Locale.ENGLISH));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UiStyle.BACKGROUND);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, UiStyle.BORDER),
                BorderFactory.createEmptyBorder(12, 24, 12, 24)));
        header.add(titles, BorderLayout.WEST);
        header.add(UiStyle.label(today, Font.PLAIN, 13, UiStyle.MUTED), BorderLayout.EAST);
        return header;
    }

    private JPanel createSidebar() {
        // The sidebar fades from one colour at the top to another at the bottom.
        JPanel sidebar = new JPanel(new BorderLayout(0, 28)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, UiStyle.SIDEBAR, 0, getHeight(), UiStyle.SIDEBAR_END));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        sidebar.setPreferredSize(new Dimension(232, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(22, 14, 22, 14));

        JLabel brand = UiStyle.label("Pharmacy Manager", Font.BOLD, 15, Color.WHITE);
        brand.setIcon(icon(5));
        brand.setIconTextGap(10);
        sidebar.add(brand, BorderLayout.NORTH);

        menu.setOpaque(false);
        JPanel holder = new JPanel(new BorderLayout()); // keeps the buttons at the top
        holder.setOpaque(false);
        holder.add(menu, BorderLayout.NORTH);
        sidebar.add(holder, BorderLayout.CENTER);
        return sidebar;
    }

    private void addScreen(String name, String description, JPanel screen) {
        content.add(screen, name);

        JButton button = new JButton(name, icon(menu.getComponentCount())) {
            @Override
            protected void paintComponent(Graphics g) {
                if (isSelected() || getModel().isRollover()) {
                    Graphics2D g2 = UiStyle.smooth(g);
                    g2.setColor(isSelected() ? Color.WHITE : new Color(255, 255, 255, 35));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                    g2.dispose();
                }
                super.paintComponent(g);
            }
        };
        button.setFont(UiStyle.font(Font.PLAIN, 14));
        button.setForeground(Color.WHITE);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setIconTextGap(12);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(11, 12, 11, 12));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> {
            cards.show(content, name);
            title.setText(name);
            subtitle.setText(description);
            for (Component item : menu.getComponents()) {
                ((JButton) item).setSelected(item == button);
                item.setForeground(item == button ? UiStyle.ACCENT : Color.WHITE);
            }
            menu.repaint();
        });
        menu.add(button);
    }

    /** Small drawn icons: 0-4 for the menu, 5 for the logo. */
    private Icon icon(int type) {
        int size = type == 5 ? 30 : 18;
        return new Icon() {
            public int getIconWidth() {
                return size;
            }

            public int getIconHeight() {
                return size;
            }

            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = UiStyle.smooth(g);
                g2.translate(x, y);
                g2.setColor(c.getForeground()); // same colour as the button text
                g2.setStroke(new BasicStroke(1.7f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                switch (type) {
                    case 0: // dashboard
                        for (int i = 0; i < 4; i++) {
                            g2.drawRoundRect(2 + (i % 2) * 8, 2 + (i / 2) * 8, 6, 6, 2, 2);
                        }
                        break;
                    case 1: // inventory box
                        g2.drawRoundRect(2, 6, 14, 10, 2, 2);
                        g2.drawRect(1, 2, 16, 4);
                        g2.drawLine(7, 10, 11, 10);
                        break;
                    case 2: // clock
                        g2.drawOval(1, 1, 15, 15);
                        g2.drawLine(9, 5, 9, 9);
                        g2.drawLine(9, 9, 12, 11);
                        break;
                    case 3: // banknote
                        g2.drawRoundRect(1, 4, 16, 11, 3, 3);
                        g2.drawOval(6, 7, 5, 5);
                        break;
                    case 4: // magnifier
                        g2.drawOval(2, 2, 10, 10);
                        g2.drawLine(11, 11, 16, 16);
                        break;
                    default: // logo: a medical cross
                        g2.setColor(Color.WHITE);
                        g2.fillRoundRect(0, 0, 30, 30, 10, 10);
                        g2.setColor(UiStyle.ACCENT);
                        g2.fillRoundRect(12, 6, 6, 18, 3, 3);
                        g2.fillRoundRect(6, 12, 18, 6, 3, 3);
                        break;
                }
                g2.dispose();
            }
        };
    }
}
