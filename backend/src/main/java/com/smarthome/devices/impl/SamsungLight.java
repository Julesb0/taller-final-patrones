package com.smarthome.devices.impl;

import com.smarthome.devices.Light;

public class SamsungLight extends Light {
    public SamsungLight(String id) {
        super(id, "Samsung");
    }

    @Override
    public void turnOn() {
        isOn = true;
        brightness = 100;
        System.out.println("[SAMSUNG LIGHT] " + id + " powered on");
    }

    @Override
    public void turnOff() {
        isOn = false;
        brightness = 0;
        System.out.println("[SAMSUNG LIGHT] " + id + " powered off");
    }
}
