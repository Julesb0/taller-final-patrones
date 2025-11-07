package main.adapters;

import main.devices.ISmartDevice;

/**
 * Patron ADAPTER
 * Convierte la interfaz de la API legacy de Samsung
 * a la interfaz estandar ISmartDevice
 */
public class SamsungDeviceAdapter implements ISmartDevice {
    private LegacySamsungAPI legacyDevice;
    private String deviceType;
    
    public SamsungDeviceAdapter(String deviceType) {
        this.deviceType = deviceType;
        this.legacyDevice = new LegacySamsungAPI("Samsung-" + deviceType);
    }
    
    @Override
    public void turnOn() {
        legacyDevice.activate();
    }
    
    @Override
    public void turnOff() {
        legacyDevice.deactivate();
    }
    
    @Override
    public String getStatus() {
        return legacyDevice.getState().equals("ON") ? "Encendido" : "Apagado";
    }
    
    @Override
    public String getDeviceType() {
        return deviceType;
    }
    
    @Override
    public String getBrand() {
        return "Samsung (Adapted)";
    }
}
