package view;

import javax.swing.*;
import java.awt.*;

/** The list of medicine batches with filters and the add / edit form. */
class Inventory extends JPanel {

    Inventory() {
        setLayout(new BorderLayout());
        JPanel page = UiStyle.page();

        JComboBox<String> status = UiStyle.combo(UiStyle.STATUSES);
        status.insertItemAt("All statuses", 0);
        status.setSelectedIndex(0);

        JPanel filters = UiStyle.row(
                UiStyle.field("Search", UiStyle.textField(18)),
                UiStyle.field("Category", UiStyle.combo("All categories")),
                UiStyle.field("Status", status),
                UiStyle.field(" ", UiStyle.button("Search")));

        JButton add = UiStyle.button("+  Add Batch");
        JButton edit = UiStyle.outlineButton("Edit");
        JButton delete = UiStyle.outlineButton("Delete");
        delete.setForeground(UiStyle.RED);
        add.addActionListener(e -> showForm("Add Batch"));
        edit.addActionListener(e -> showForm("Edit Batch"));

        JPanel actions = new JPanel(new BorderLayout());
        actions.setOpaque(false);
        actions.add(UiStyle.row(add, edit, delete), BorderLayout.WEST);
        actions.add(UiStyle.outlineButton("Undo"), BorderLayout.EAST);

        page.add(filters, BorderLayout.NORTH);
        page.add(UiStyle.tableCard(null, UiStyle.batchTable("No batches yet")), BorderLayout.CENTER);
        page.add(actions, BorderLayout.SOUTH);
        add(page);
    }

    /** The pop-up form. Save and Cancel only close it for now. */
    private void showForm(String title) {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), title,
                Dialog.ModalityType.APPLICATION_MODAL);

        JComboBox<String> category = UiStyle.combo();
        category.setEditable(true); // staff can type a new category
        ((JComponent) category.getEditor().getEditorComponent())
                .setBorder(BorderFactory.createEmptyBorder());

        JPanel fields = new JPanel(new GridLayout(0, 2, 16, 12));
        fields.setOpaque(false);
        fields.add(UiStyle.field("Batch number", UiStyle.textField(18)));
        fields.add(UiStyle.field("Medicine name", UiStyle.textField(18)));
        fields.add(UiStyle.field("Description", UiStyle.textField(18)));
        fields.add(UiStyle.field("Category", category));
        fields.add(UiStyle.field("Quantity", UiStyle.textField(18)));
        fields.add(UiStyle.field("Purchase price (Rs.)", UiStyle.textField(18)));
        fields.add(UiStyle.field("Date received (YYYY-MM-DD)", UiStyle.textField(18)));
        fields.add(UiStyle.field("Expiry date (YYYY-MM-DD)", UiStyle.textField(18)));
        fields.add(UiStyle.field("Storage location", UiStyle.textField(18)));
        fields.add(UiStyle.field("Supplier name", UiStyle.textField(18)));
        fields.add(UiStyle.field("Recall reason", UiStyle.combo(UiStyle.RECALL_REASONS)));
        fields.add(UiStyle.field("Status", UiStyle.combo(UiStyle.STATUSES)));

        JButton save = UiStyle.button("Save");
        JButton cancel = UiStyle.outlineButton("Cancel");
        save.addActionListener(e -> dialog.dispose());
        cancel.addActionListener(e -> dialog.dispose());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttons.setOpaque(false);
        buttons.add(cancel);
        buttons.add(save);

        JPanel page = UiStyle.page();
        page.add(UiStyle.label(title, Font.BOLD, 18, UiStyle.TEXT), BorderLayout.NORTH);
        page.add(fields, BorderLayout.CENTER);
        page.add(buttons, BorderLayout.SOUTH);

        dialog.setContentPane(page);
        dialog.getRootPane().setDefaultButton(save);
        dialog.pack();
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
}
