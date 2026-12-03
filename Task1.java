import java.awt.*;
import javax.swing.*;

public class Task1 extends JFrame {
    Task1() {
        JTextField prev = new JTextField(), cur = new JTextField();
        JComboBox<String> plan = new JComboBox<>(new String[]{"День", "Ніч", "Стандарт"});
        double[] price = {4.32, 2.16, 4.32}; // грн за кВт
        JButton btn = new JButton("Розрахувати до сплати");
        JLabel res = new JLabel();

        btn.addActionListener(e -> {
            try {
                int a = Integer.parseInt(prev.getText()), b = Integer.parseInt(cur.getText());
                if (a < 0 || b <= a) throw new NumberFormatException();
                res.setText(String.format("%.2f грн", (b - a) * price[plan.getSelectedIndex()]));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Некоректні показання");
            }
        });

        setLayout(new GridLayout(0, 2));
        add(new JLabel("Попередні:")); add(prev);
        add(new JLabel("Поточні:")); add(cur);
        add(plan); add(btn); add(res);
        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Task1());
    }
}
