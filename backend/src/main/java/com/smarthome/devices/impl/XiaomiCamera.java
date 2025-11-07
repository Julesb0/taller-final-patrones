package com.smarthome.devices.impl;

import com.smarthome.devices.Camera;

public class XiaomiCamera extends Camera {
    public XiaomiCamera(String id) {
        super(id, "Xiaomi");
    }

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println("[XIAOMI CAMERA] " + id + " activada");
    }

    @Override
    public void turnOff() {
        isOn = false;
        isRecording = false;
        System.out.println("[XIAOMI CAMERA] " + id + " desactivada");
    }
}
