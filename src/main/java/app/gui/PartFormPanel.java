package app.gui;

import javax.swing.*;
import java.awt.*;

public class PartFormPanel extends JDialog {
    public PartFormPanel(JFrame parent) {
        super(parent, "Нова част", true);
        setLayout(new GridLayout(6, 2, 10, 5));
        setSize(400, 300);
        setLocationRelativeTo(parent);

        JTextField nameField = new JTextField();
        JTextField codeField = new JTextField();
        JTextField categoryField = new JTextField();
        JTextField buyPriceField = new JTextField();
        JTextField sellPriceField = new JTextField();
        JTextField manufacturerIdField = new JTextField();

        add(new JLabel("Име:")); add(nameField);
        add(new JLabel("Код:")); add(codeField);
        add(new JLabel("Категория:")); add(categoryField);
        add(new JLabel("Покупна цена:")); add(buyPriceField);
        add(new JLabel("Продажна цена:")); add(sellPriceField);
        add(new JLabel("ID на производител:")); add(manufacturerIdField);

        JButton saveBtn = new JButton("Запиши");
        saveBtn.addActionListener(e -> {
            // TODO: insert into DB
            dispose();
        });

        add(new JLabel());
        add(saveBtn);
    }
}
