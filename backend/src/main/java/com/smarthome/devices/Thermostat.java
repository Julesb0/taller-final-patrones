package com.smarthome.devices;

public abstract class Thermostat implements ISmartDevice {
    protected String id;
    protected String manufacturer;
    protected boolean isOn;
    protected double temperature;

    public Thermostat(String id, String manufacturer) {
        this.id = id;
        this.manufacturer = manufacturer;
        this.isOn = false;
        this.temperature = 20.0;
    }

    public void setTemperature(double temperature) {
        if (temperature >= 10.0 && temperature <= 35.0) {
            this.temperature = temperature;
        }
    }

    public double getTemperature() {
        return temperature;
    }

    @Override
    public String getDeviceType() {
        return "Thermostat";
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
        return isOn ? "ON (Temp: " + temperature + "C)" : "OFF";
    }
}
