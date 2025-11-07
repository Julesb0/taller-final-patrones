package com.smarthome.config;

// SINGLETON PATTERN: Garantiza una unica instancia global del gestor de configuracion
public class ConfigManager {
    private static ConfigManager instance;
    private String systemName;
    private String version;
    private boolean debugMode;

    private ConfigManager() {
        this.systemName = "SmartHome Control System";
        this.version = "1.0.0";
        this.debugMode = false;
    }

    public static synchronized ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    public void load() {
        System.out.println("[CONFIG] Configuraciones cargadas: " + systemName + " v" + version);
    }

    public String getSystemName() {
        return systemName;
    }

    public String getVersion() {
        return version;
    }

    public boolean isDebugMode() {
        return debugMode;
    }

    public void setDebugMode(boolean debugMode) {
        this.debugMode = debugMode;
    }
}
