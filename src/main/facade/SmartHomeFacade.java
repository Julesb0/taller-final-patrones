package main.facade;

import main.devices.*;
import main.factories.*;
import main.decorators.*;
import main.config.ConfigManager;
import java.util.ArrayList;
import java.util.List;

/**
 * Patron FACADE
 * Proporciona una interfaz simplificada para el subsistema complejo
 * de gestion de dispositivos inteligentes
 */
public class SmartHomeFacade {
    private SmartDeviceFactory currentFactory;
    private List<ISmartDevice> devices;
    private ConfigManager config;
    
    public SmartHomeFacade() {
        this.devices = new ArrayList<>();
        this.config = ConfigManager.getInstance();
        this.currentFactory = new PhilipsFactory();
    }
    
    public void setFactory(String brand) {
        switch (brand.toLowerCase()) {
            case "philips":
                currentFactory = new PhilipsFactory();
                break;
            case "xiaomi":
                currentFactory = new XiaomiFactory();
                break;
            case "samsung":
                currentFactory = new SamsungFactory();
                break;
            default:
                System.out.println("[FACADE] Marca no reconocida, usando Philips por defecto");
                currentFactory = new PhilipsFactory();
        }
        System.out.println("[FACADE] Fabrica cambiada a: " + currentFactory.getBrandName());
    }
    
    public ISmartDevice addLight(boolean withLogging, boolean withSecurity) {
        Light light = currentFactory.createLight();
        ISmartDevice device = light;
        
        if (withLogging) {
            device = new LoggerDecorator(device);
        }
        if (withSecurity) {
            device = new SecurityDecorator(device);
        }
        
        devices.add(device);
        System.out.println("[FACADE] Luz agregada al sistema");
        return device;
    }
    
    public ISmartDevice addThermostat(boolean withLogging, boolean withEnergy) {
        Thermostat thermostat = currentFactory.createThermostat();
        ISmartDevice device = thermostat;
        
        if (withLogging) {
            device = new LoggerDecorator(device);
        }
        if (withEnergy) {
            device = new EnergyMonitorDecorator(device);
        }
        
        devices.add(device);
        System.out.println("[FACADE] Termostato agregado al sistema");
        return device;
    }
    
    public ISmartDevice addCamera(boolean withSecurity, boolean withLogging) {
        Camera camera = currentFactory.createCamera();
        ISmartDevice device = camera;
        
        if (withSecurity) {
            device = new SecurityDecorator(device);
        }
        if (withLogging) {
            device = new LoggerDecorator(device);
        }
        
        devices.add(device);
        System.out.println("[FACADE] Camara agregada al sistema");
        return device;
    }
    
    public void activateAllDevices() {
        System.out.println("\n[FACADE] Activando todos los dispositivos...");
        for (ISmartDevice device : devices) {
            device.turnOn();
        }
        System.out.println("[FACADE] Todos los dispositivos activados\n");
    }
    
    public void deactivateAllDevices() {
        System.out.println("\n[FACADE] Desactivando todos los dispositivos...");
        for (ISmartDevice device : devices) {
            device.turnOff();
        }
        System.out.println("[FACADE] Todos los dispositivos desactivados\n");
    }
    
    public void activateSecurityMode() {
        System.out.println("\n[FACADE] Activando modo de seguridad...");
        config.setSystemMode("Seguridad");
        
        for (ISmartDevice device : devices) {
            if (device.getDeviceType().equals("Camara")) {
                device.turnOn();
            } else {
                device.turnOff();
            }
        }
        System.out.println("[FACADE] Modo de seguridad activado\n");
    }
    
    public void activateComfortMode() {
        System.out.println("\n[FACADE] Activando modo confort...");
        config.setSystemMode("Confort");
        
        for (ISmartDevice device : devices) {
            device.turnOn();
        }
        System.out.println("[FACADE] Modo confort activado\n");
    }
    
    public List<ISmartDevice> getAllDevices() {
        return new ArrayList<>(devices);
    }
    
    public void removeDevice(ISmartDevice device) {
        devices.remove(device);
        System.out.println("[FACADE] Dispositivo eliminado del sistema");
    }
    
    public void clearAllDevices() {
        devices.clear();
        System.out.println("[FACADE] Todos los dispositivos eliminados");
    }
    
    public int getDeviceCount() {
        return devices.size();
    }
}
