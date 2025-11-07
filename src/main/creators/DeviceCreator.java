package main.creators;

import main.devices.ISmartDevice;
import main.devices.impl.*;

/**
 * Patron FACTORY METHOD
 * Define una interfaz para crear objetos, pero permite a las subclases
 * decidir que clase instanciar
 */
public abstract class DeviceCreator {
    public abstract ISmartDevice createDevice(String brand, String type);
    
    public ISmartDevice getDevice(String brand, String type) {
        ISmartDevice device = createDevice(brand, type);
        if (device != null) {
            System.out.println("[FACTORY] Dispositivo creado: " + brand + " " + type);
        }
        return device;
    }
}
