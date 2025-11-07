package com.smarthome.devices.impl;

import com.smarthome.devices.Thermostat;

public class XiaomiThermostat extends Thermostat {
    public XiaomiThermostat(String id) {
        super(id, "Xiaomi");
    }

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println("[XIAOMI THERMOSTAT] " + id + " iniciado a " + temperature + "C");
    }

    @Override
    public void turnOff() {
        isOn = false;
        System.out.println("[XIAOMI THERMOSTAT] " + id + " detenido");
    }
}
