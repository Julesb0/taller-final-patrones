package com.smarthome.devices;

public abstract class Light implements ISmartDevice {
    protected String id;
    protected String manufacturer;
    protected boolean isOn;
    protected int brightness;

    public Light(String id, String manufacturer) {
        this.id = id;
        this.manufacturer = manufacturer;
        this.isOn = false;
        this.brightness = 0;
    }

    public void setBrightness(int brightness) {
        if (brightness >= 0 && brightness <= 100) {
            this.brightness = brightness;
        }
    }

    public int getBrightness() {
        return brightness;
    }

    @Override
    public String getDeviceType() {
        return "Light";
    }

    @Override
    public String getManufacturer() {
        return manufacturer;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getStatus() {
        return isOn ? "ON (Brightness: " + brightness + "%)" : "OFF";
    }
}
