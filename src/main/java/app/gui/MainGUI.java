package app.gui;

import app.db.DatabaseManager;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class MainGUI extends JFrame {
    private final JTextArea partListArea;

    public MainGUI() {
        super("Авточасти - Магазин");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 400);

        partListArea = new JTextArea();
        partListArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(partListArea);

        JButton loadPartsBtn = new JButton("Зареди части");
        loadPartsBtn.addActionListener(e -> loadParts());

        JButton addPartBtn = new JButton("Добави част");
        addPartBtn.addActionListener(e -> new PartFormPanel(this).setVisible(true));

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(loadPartsBtn);
        buttonPanel.add(addPartBtn);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void loadParts() {
        try (Connection conn = DatabaseManager.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT p.name, p.code, p.category, p.buy_price, p.sell_price, m.name AS manufacturer " +
                     "FROM parts p LEFT JOIN manufacturers m ON p.manufacturer_id = m.id")) {

            StringBuilder sb = new StringBuilder();
            while (rs.next()) {
                sb.append("Част: ").append(rs.getString("name"))
                        .append("\nКод: ").append(rs.getString("code"))
                        .append("\nКатегория: ").append(rs.getString("category"))
                        .append("\nПокупна цена: ").append(rs.getDouble("buy_price"))
                        .append("\nПродажна цена: ").append(rs.getDouble("sell_price"))
                        .append("\nПроизводител: ").append(rs.getString("manufacturer"))
                        .append("\n------------------------\n");
            }
            partListArea.setText(sb.toString());
        } catch (Exception e) {
            partListArea.setText("Грешка при зареждане: " + e.getMessage());
        }
    }

}
