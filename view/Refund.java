package view;

import javax.swing.*;
import java.awt.*;

/** Refunds that suppliers owe for pulled batches. */
class Refund extends JPanel {

    Refund() {
        setLayout(new BorderLayout());
        JPanel page = UiStyle.page();

        JPanel record = UiStyle.card();
        record.add(UiStyle.label("Record a refund request", Font.BOLD, 15, UiStyle.TEXT),
                BorderLayout.NORTH);
        record.add(UiStyle.row(
                UiStyle.field("Batch number", UiStyle.textField(10)),
                UiStyle.field("Supplier", UiStyle.textField(14)),
                UiStyle.field("Amount (Rs.)", UiStyle.textField(9)),
                UiStyle.field(" ", UiStyle.button("Record Refund"))), BorderLayout.CENTER);

        JPanel summary = new JPanel(new BorderLayout());
        summary.setOpaque(false);
        summary.add(UiStyle.label("Outstanding amount: Rs. 0", Font.BOLD, 16, UiStyle.AMBER),
                BorderLayout.WEST);
        summary.add(UiStyle.combo("All refunds", "Pending", "Received"), BorderLayout.EAST);

        JPanel top = new JPanel(new BorderLayout(0, 16));
        top.setOpaque(false);
        top.add(record, BorderLayout.NORTH);
        top.add(summary, BorderLayout.SOUTH);

        page.add(top, BorderLayout.NORTH);
        page.add(UiStyle.tableCard(null, UiStyle.table("No refunds recorded",
                "Batch No", "Supplier", "Amount (Rs.)", "Requested On", "Status")),
                BorderLayout.CENTER);
        page.add(UiStyle.row(UiStyle.button("Mark as Received")), BorderLayout.SOUTH);
        add(page);
    }
}
