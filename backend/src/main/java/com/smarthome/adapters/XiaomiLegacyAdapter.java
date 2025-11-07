package com.smarthome.adapters;

import com.smarthome.devices.ISmartDevice;

// ADAPTER PATTERN: Adapta la API legacy de Xiaomi a la interfaz estandar ISmartDevice
public class XiaomiLegacyAdapter implements ISmartDevice {
    private LegacyXiaomiAPI legacyDevice;
    private String deviceType;

    public XiaomiLegacyAdapter(LegacyXiaomiAPI legacyDevice, String deviceType) {
        this.legacyDevice = legacyDevice;
        this.deviceType = deviceType;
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
        return legacyDevice.isPowered() ? "ON" : "OFF";
    }

    @Override
    public String getDeviceType() {
        return deviceType;
    }

    @Override
    public String getManufacturer() {
        return "Xiaomi Legacy";
    }

    @Override
    public String getId() {
        return legacyDevice.getDeviceId();
    }
}
