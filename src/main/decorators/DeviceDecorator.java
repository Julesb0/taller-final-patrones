package main.decorators;

import main.devices.ISmartDevice;

/**
 * Patron DECORATOR
 * Clase base abstracta para decoradores que anaden funcionalidad
 * a los dispositivos sin modificar su estructura
 */
public abstract class DeviceDecorator implements ISmartDevice {
    protected ISmartDevice wrappedDevice;
    
    public DeviceDecorator(ISmartDevice device) {
        this.wrappedDevice = device;
    }
    
    @Override
    public void turnOn() {
        wrappedDevice.turnOn();
    }
    
    @Override
    public void turnOff() {
        wrappedDevice.turnOff();
    }
    
    @Override
    public String getStatus() {
        return wrappedDevice.getStatus();
    }
    
    @Override
    public String getDeviceType() {
        return wrappedDevice.getDeviceType();
    }
    
    @Override
    public String getBrand() {
        return wrappedDevice.getBrand();
    }
}
