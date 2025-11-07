package com.smarthome.devices.impl;

import com.smarthome.devices.Thermostat;

public class SamsungThermostat extends Thermostat {
    public SamsungThermostat(String id) {
        super(id, "Samsung");
    }

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println("[SAMSUNG THERMOSTAT] " + id + " started at " + temperature + "C");
    }

    @Override
    public void turnOff() {
        isOn = false;
        System.out.println("[SAMSUNG THERMOSTAT] " + id + " stopped");
    }
}
