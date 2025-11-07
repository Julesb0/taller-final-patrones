package com.smarthome.devices.impl;

import com.smarthome.devices.Thermostat;

public class PhilipsThermostat extends Thermostat {
    public PhilipsThermostat(String id) {
        super(id, "Philips");
    }

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println("[PHILIPS THERMOSTAT] " + id + " encendido a " + temperature + "C");
    }

    @Override
    public void turnOff() {
        isOn = false;
        System.out.println("[PHILIPS THERMOSTAT] " + id + " apagado");
    }
}
