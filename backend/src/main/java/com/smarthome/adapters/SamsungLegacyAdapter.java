package com.smarthome.adapters;

import com.smarthome.devices.ISmartDevice;

// ADAPTER PATTERN: Adapta la API legacy de Samsung a la interfaz estandar ISmartDevice
public class SamsungLegacyAdapter implements ISmartDevice {
    private LegacySamsungAPI legacyDevice;
    private String deviceType;

    public SamsungLegacyAdapter(LegacySamsungAPI legacyDevice, String deviceType) {
        this.legacyDevice = legacyDevice;
        this.deviceType = deviceType;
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
        return legacyDevice.getState() == 1 ? "ON" : "OFF";
    }

    @Override
    public String getDeviceType() {
        return deviceType;
    }

    @Override
    public String getManufacturer() {
        return "Samsung Legacy";
    }

    @Override
    public String getId() {
        return legacyDevice.getId();
    }
}
