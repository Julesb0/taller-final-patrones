package main;

import main.ui.SmartHomeUI;
import main.config.ConfigManager;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Inicializar configuracion del sistema (Singleton)
        ConfigManager config = ConfigManager.getInstance();
        config.loadConfiguration();
        
        // Lanzar interfaz grafica
        SwingUtilities.invokeLater(() -> {
            SmartHomeUI ui = new SmartHomeUI();
            ui.setVisible(true);
        });
    }
}
