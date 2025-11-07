package com.smarthome.devices.impl;

import com.smarthome.devices.Camera;

public class SamsungCamera extends Camera {
    public SamsungCamera(String id) {
        super(id, "Samsung");
    }

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println("[SAMSUNG CAMERA] " + id + " powered on");
    }

    @Override
    public void turnOff() {
        isOn = false;
        isRecording = false;
        System.out.println("[SAMSUNG CAMERA] " + id + " powered off");
    }
}
