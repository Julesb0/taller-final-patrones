package com.smarthome.devices.impl;

import com.smarthome.devices.Light;

public class PhilipsLight extends Light {
    public PhilipsLight(String id) {
        super(id, "Philips");
    }

    @Override
    public void turnOn() {
        isOn = true;
        brightness = 100;
        System.out.println("[PHILIPS LIGHT] " + id + " encendida al 100%");
    }

    @Override
    public void turnOff() {
        isOn = false;
        brightness = 0;
        System.out.println("[PHILIPS LIGHT] " + id + " apagada");
    }
}
