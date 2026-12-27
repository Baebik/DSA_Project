package view;

import javax.swing.*;
import java.awt.*;

/** Two tabs: expiry monitoring and the recall pull worklist. */
class ExpiryRecall extends JPanel {

    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final JButton expiryTab = UiStyle.button("Expiry Monitoring");
    private final JButton recallTab = UiStyle.outlineButton("Recall & Pull Worklist");

    ExpiryRecall() {
        setLayout(new BorderLayout());
        setBackground(UiStyle.BACKGROUND);

        JPanel tabs = UiStyle.row(expiryTab, recallTab);
        tabs.setBorder(BorderFactory.createEmptyBorder(16, 24, 0, 24));

        content.add(expiryPage(), "expiry");
        content.add(recallPage(), "recall");
        expiryTab.addActionListener(e -> showTab("expiry", expiryTab, recallTab));
        recallTab.addActionListener(e -> showTab("recall", recallTab, expiryTab));

        add(tabs, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
    }

    private void showTab(String name, JButton selected, JButton other) {
        cards.show(content, name);
        selected.setBackground(UiStyle.ACCENT);
        selected.setForeground(Color.WHITE);
        other.setBackground(Color.WHITE);
        other.setForeground(UiStyle.TEXT);
    }

    private JTextField daysField(String days) {
        JTextField field = UiStyle.textField(7);
        field.setText(days);
        return field;
    }

    private JPanel expiryPage() {
        JPanel page = UiStyle.page();

        JPanel controls = UiStyle.row(
                UiStyle.field("Critical (days)", daysField("7")),
                UiStyle.field("Warning (days)", daysField("30")),
                UiStyle.field("Upcoming (days)", daysField("90")),
                UiStyle.field(" ", UiStyle.outlineButton("Apply")),
                UiStyle.field("Show", UiStyle.combo(
                        "All", "Expired", "Critical", "Warning", "Upcoming", "Safe")));

        // Colour key for the urgency levels.
        JPanel key = UiStyle.row();
        for (String level : new String[] {"Expired", "Critical", "Warning", "Upcoming", "Safe"}) {
            key.add(UiStyle.label("\u25CF " + level + "    ", Font.BOLD, 12,
                    UiStyle.statusColour(level)));
        }

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(UiStyle.row(UiStyle.button("Mark as Pulled")), BorderLayout.WEST);
        bottom.add(key, BorderLayout.EAST);

        page.add(controls, BorderLayout.NORTH);
        page.add(UiStyle.tableCard(null, UiStyle.table("No active batches to monitor",
                "Urgency", "Batch No", "Medicine", "Expiry Date", "Days Left", "Location", "Status")),
                BorderLayout.CENTER);
        page.add(bottom, BorderLayout.SOUTH);
        return page;
    }

    private JPanel recallPage() {
        JPanel page = UiStyle.page();

        JComboBox<String> reason = UiStyle.combo(UiStyle.RECALL_REASONS);
        reason.removeItem("None");
        JPanel controls = UiStyle.row(
                UiStyle.field("Batch number", UiStyle.textField(14)),
                UiStyle.field("Recall reason", reason),
                UiStyle.field(" ", UiStyle.button("Add to Worklist")));

        JPanel bottom = UiStyle.row(UiStyle.button("Complete Next Removal"), UiStyle.label(
                "Manufacturer recalls and wrong supplies go to the front of the list.",
                Font.PLAIN, 12, UiStyle.MUTED));

        page.add(controls, BorderLayout.NORTH);
        page.add(UiStyle.tableCard(null, UiStyle.table("The pull worklist is empty",
                "Order", "Batch No", "Medicine", "Reason", "Priority", "Location")),
                BorderLayout.CENTER);
        page.add(bottom, BorderLayout.SOUTH);
        return page;
    }
}
