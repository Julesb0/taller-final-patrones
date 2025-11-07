package com.smarthome.devices;

public interface ISmartDevice {
    void turnOn();
    void turnOff();
    String getStatus();
    String getDeviceType();
    String getManufacturer();
    String getId();
}
