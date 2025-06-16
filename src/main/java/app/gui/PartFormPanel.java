package app.gui;
import app.db.DatabaseManager;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class PartFormPanel extends JDialog {
    public PartFormPanel(JFrame parent) {
        super(parent, "Нова част", true);
        setLayout(new GridLayout(9, 2, 10, 5));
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
            try (Connection conn = DatabaseManager.connect()) {
                String sql = "INSERT INTO parts (name, code, category, buy_price, sell_price, manufacturer_id) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, nameField.getText());
                stmt.setString(2, codeField.getText());
                stmt.setString(3, categoryField.getText().toUpperCase());
                stmt.setDouble(4, Double.parseDouble(buyPriceField.getText()));
                stmt.setDouble(5, Double.parseDouble(sellPriceField.getText()));
                stmt.setInt(6, Integer.parseInt(manufacturerIdField.getText()));
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Успешно добавена част.");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Грешка при запис: " + ex.getMessage());
            }
        });

        add(new JLabel());
        add(saveBtn);
    }
}
