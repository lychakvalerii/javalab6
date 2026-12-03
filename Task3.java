import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;

public class Task3 extends JFrame {
    JPanel panel = new JPanel();
    JTable table;

    Task3() {
        String[][] data = {{"101", "Київ", "08:30", "1", "Вчасно"}, {"205", "Львів", "10:15", "3", "Запізнюється"}};
        String[] cols = {"Рейс", "Напрямок", "Час", "Платформа", "Статус"};
        DefaultTableModel model = new DefaultTableModel(data, cols);
        table = new JTable(model);
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        // меню
        JMenu file = new JMenu("Файл"), search = new JMenu("Пошук"), help = new JMenu("Довідка");
        file.add("Додати рейс").addActionListener(e -> {
            sorter.setRowFilter(null);
            model.addRow(new String[]{"", "", "", "", "Вчасно"});
        });
        file.add("Очистити таблицю").addActionListener(e -> model.setRowCount(0));
        file.add("Вихід").addActionListener(e -> System.exit(0));
        search.add("За напрямком").addActionListener(e -> {
            String s = JOptionPane.showInputDialog("Напрямок:");
            if (s != null) sorter.setRowFilter(RowFilter.regexFilter("(?iu)\\Q" + s, 1));
        });
        help.add("Про програму").addActionListener(e -> JOptionPane.showMessageDialog(this, "Личак Валерій, 241(а)"));
        JMenuBar bar = new JMenuBar();
        bar.add(file); bar.add(search); bar.add(help);
        setJMenuBar(bar);

        // для обраного рейсу
        button("Видалити", () -> model.removeRow(table.convertRowIndexToModel(table.getSelectedRow())));
        button("Вчасно", () -> table.setValueAt("Вчасно", table.getSelectedRow(), 4));
        button("Запізнюється", () -> table.setValueAt("Запізнюється", table.getSelectedRow(), 4));

        add(new JScrollPane(table));
        add(panel, BorderLayout.SOUTH);
        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    void button(String text, Runnable action) {
        JButton b = new JButton(text);
        b.addActionListener(e -> { if (table.getSelectedRow() >= 0) action.run(); });
        panel.add(b);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Task3());
    }
}
