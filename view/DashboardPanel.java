package view;

import javax.swing.*;
import java.awt.*;

/** Summary cards, expiry alerts and recently added batches. */
class DashboardPanel extends JPanel {

    DashboardPanel() {
        setLayout(new BorderLayout());
        JPanel page = UiStyle.page();

        JPanel summary = new JPanel(new GridLayout(1, 4, 14, 0));
        summary.setOpaque(false);
        summary.add(statCard("Total Batches", "0", UiStyle.ACCENT));
        summary.add(statCard("Expiring Soon", "0", UiStyle.AMBER));
        summary.add(statCard("Expired", "0", UiStyle.RED));
        summary.add(statCard("Pending Refunds", "Rs. 0", UiStyle.GREEN));

        JPanel tables = new JPanel(new GridLayout(2, 1, 0, 16));
        tables.setOpaque(false);
        tables.add(UiStyle.tableCard("Upcoming Expiry Alerts", UiStyle.table("No expiry alerts",
                "Batch No", "Medicine", "Expiry Date", "Days Left", "Urgency")));
        tables.add(UiStyle.tableCard("Recently Added Batches", UiStyle.table("No batches added yet",
                "Batch No", "Medicine", "Category", "Qty", "Received")));

        page.add(summary, BorderLayout.NORTH);
        page.add(tables, BorderLayout.CENTER);
        add(page);
    }

    /** A solid colour card with a large number. */
    private JPanel statCard(String title, String value, Color colour) {
        JPanel card = new JPanel(new BorderLayout(0, 6)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = UiStyle.smooth(g);
                g2.setPaint(new GradientPaint(0, 0, colour, getWidth(), getHeight(), colour.darker()));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));
        card.add(UiStyle.label(title, Font.BOLD, 13, Color.WHITE), BorderLayout.NORTH);
        card.add(UiStyle.label(value, Font.BOLD, 28, Color.WHITE), BorderLayout.CENTER);
        return card;
    }
}
