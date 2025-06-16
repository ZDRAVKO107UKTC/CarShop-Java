package app;

import app.db.DatabaseManager;
import app.gui.MainGUI;

public class App {
    public static void main(String[] args) {
        DatabaseManager.createTables();
        javax.swing.SwingUtilities.invokeLater(MainGUI::new);
    }
}
