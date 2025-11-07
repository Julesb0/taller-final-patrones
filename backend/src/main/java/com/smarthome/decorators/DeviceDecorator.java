package com.smarthome.decorators;

import com.smarthome.devices.ISmartDevice;

// DECORATOR PATTERN: Clase base para decoradores que agregan funcionalidad
public abstract class DeviceDecorator implements ISmartDevice {
    protected ISmartDevice decoratedDevice;

    public DeviceDecorator(ISmartDevice device) {
        this.decoratedDevice = device;
    }

    @Override
    public void turnOn() {
        decoratedDevice.turnOn();
    }

    @Override
    public void turnOff() {
        decoratedDevice.turnOff();
    }

    @Override
    public String getStatus() {
        return decoratedDevice.getStatus();
    }

    @Override
    public String getDeviceType() {
        return decoratedDevice.getDeviceType();
    }

    @Override
    public String getManufacturer() {
        return decoratedDevice.getManufacturer();
    }

    @Override
    public String getId() {
        return decoratedDevice.getId();
    }
}
