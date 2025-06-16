package app.gui;

import javax.swing.*;
import java.awt.*;

public class MainGUI extends JFrame {
    private JTextArea partListArea;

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
        // Ще добавим зареждане от базата в следващата стъпка
        partListArea.setText("TODO: Зареждане от база данни...");
    }
}
