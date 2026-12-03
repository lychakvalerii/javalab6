import java.awt.*;
import javax.swing.*;

public class Task2 extends JFrame {
    JRadioButton[] gb = {new JRadioButton("5 ГБ", true), new JRadioButton("15 ГБ"), new JRadioButton("Безліміт")};
    JCheckBox[] extra = {new JCheckBox("Соцмережі"), new JCheckBox("Роумінг"), new JCheckBox("Друга SIM")};
    JComboBox<String> min = new JComboBox<>(new String[]{"100 хв", "300 хв", "1000 хв"});
    int[] gbPrice = {100, 150, 250}, extraPrice = {50, 100, 30}, minPrice = {0, 40, 90};
    JLabel total = new JLabel();

    Task2() {
        setLayout(new GridLayout(0, 3));
        ButtonGroup group = new ButtonGroup();
        for (JRadioButton r : gb) { group.add(r); add(r); r.addActionListener(e -> calc()); }
        for (JCheckBox c : extra) { add(c); c.addActionListener(e -> calc()); }
        min.addActionListener(e -> calc());

        JButton ok = new JButton("Підключити"), clear = new JButton("Скинути");
        ok.addActionListener(e -> JOptionPane.showMessageDialog(this, "Підключено! " + total.getText()));
        clear.addActionListener(e -> {
            gb[0].setSelected(true);
            for (JCheckBox c : extra) c.setSelected(false);
            min.setSelectedIndex(0);
        });
        add(min); add(ok); add(clear); add(total);
        calc();
        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    void calc() { // абонплата
        int sum = minPrice[min.getSelectedIndex()];
        for (int i = 0; i < 3; i++) {
            if (gb[i].isSelected()) sum += gbPrice[i];
            if (extra[i].isSelected()) sum += extraPrice[i];
        }
        total.setText(sum + " грн/міс");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Task2());
    }
}
