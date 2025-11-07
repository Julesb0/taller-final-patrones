package main.adapters;

import main.devices.ISmartDevice;

/**
 * Patron ADAPTER
 * Convierte la interfaz de la API legacy de Xiaomi
 * a la interfaz estandar ISmartDevice
 */
public class XiaomiDeviceAdapter implements ISmartDevice {
    private LegacyXiaomiAPI legacyDevice;
    private String deviceType;
    
    public XiaomiDeviceAdapter(String deviceType) {
        this.deviceType = deviceType;
        this.legacyDevice = new LegacyXiaomiAPI("XM-" + deviceType + "-001");
    }
    
    @Override
    public void turnOn() {
        legacyDevice.powerUp();
    }
    
    @Override
    public void turnOff() {
        legacyDevice.powerDown();
    }
    
    @Override
    public String getStatus() {
        return legacyDevice.isPowered() ? "Encendido" : "Apagado";
    }
    
    @Override
    public String getDeviceType() {
        return deviceType;
    }
    
    @Override
    public String getBrand() {
        return "Xiaomi (Adapted)";
    }
}
