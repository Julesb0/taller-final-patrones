package main.config;

import java.util.HashMap;
import java.util.Map;

/**
 * Patron SINGLETON
 * Gestiona la configuracion global del sistema SmartHome
 * Garantiza una unica instancia en toda la aplicacion
 */
public class ConfigManager {
    private static ConfigManager instance;
    private Map<String, String> configurations;
    private String systemMode;
    
    private ConfigManager() {
        configurations = new HashMap<>();
        systemMode = "Normal";
    }
    
    public static ConfigManager getInstance() {
        if (instance == null) {
            synchronized (ConfigManager.class) {
                if (instance == null) {
                    instance = new ConfigManager();
                }
            }
        }
        return instance;
    }
    
    public void loadConfiguration() {
        configurations.put("system_name", "SmartHome Control System");
        configurations.put("version", "1.0.0");
        configurations.put("max_devices", "50");
        configurations.put("auto_save", "true");
        System.out.println("[CONFIG] Configuracion cargada correctamente");
    }
    
    public String getConfiguration(String key) {
        return configurations.getOrDefault(key, "");
    }
    
    public void setConfiguration(String key, String value) {
        configurations.put(key, value);
    }
    
    public String getSystemMode() {
        return systemMode;
    }
    
    public void setSystemMode(String mode) {
        this.systemMode = mode;
        System.out.println("[CONFIG] Modo del sistema cambiado a: " + mode);
    }
}
