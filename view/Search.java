package view;

import javax.swing.*;
import java.awt.*;

/** Searching and sorting, with a panel describing the algorithm used. */
class Search extends JPanel {

    Search() {
        setLayout(new BorderLayout());
        JPanel page = UiStyle.page();

        JPanel search = UiStyle.card();
        search.add(UiStyle.row(
                UiStyle.field("Search by", UiStyle.combo("Batch number (Binary Search)",
                        "Received date (Binary Search)", "Keyword (Linear Search)")),
                UiStyle.field("Search for", UiStyle.textField(14)),
                UiStyle.field(" ", UiStyle.button("Search"))));

        JPanel sort = UiStyle.card();
        sort.add(UiStyle.row(
                UiStyle.field("Sort by", UiStyle.combo("Date received (Merge Sort)",
                        "Refund value (Quick Sort)")),
                UiStyle.field("Order", UiStyle.combo("Ascending", "Descending")),
                UiStyle.field(" ", UiStyle.button("Sort"))));

        JPanel top = new JPanel(new GridLayout(2, 1, 0, 12));
        top.setOpaque(false);
        top.add(search);
        top.add(sort);

        page.add(top, BorderLayout.NORTH);
        page.add(UiStyle.tableCard("Results", UiStyle.batchTable("Search or sort to see results")),
                BorderLayout.CENTER);
        add(page);
    }
}
