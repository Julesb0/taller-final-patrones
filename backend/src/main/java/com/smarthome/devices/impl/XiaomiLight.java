package com.smarthome.devices.impl;

import com.smarthome.devices.Light;

public class XiaomiLight extends Light {
    public XiaomiLight(String id) {
        super(id, "Xiaomi");
    }

    @Override
    public void turnOn() {
        isOn = true;
        brightness = 100;
        System.out.println("[XIAOMI LIGHT] " + id + " activada");
    }

    @Override
    public void turnOff() {
        isOn = false;
        brightness = 0;
        System.out.println("[XIAOMI LIGHT] " + id + " desactivada");
    }
}
