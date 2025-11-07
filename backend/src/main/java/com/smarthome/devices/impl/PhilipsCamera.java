package com.smarthome.devices.impl;

import com.smarthome.devices.Camera;

public class PhilipsCamera extends Camera {
    public PhilipsCamera(String id) {
        super(id, "Philips");
    }

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println("[PHILIPS CAMERA] " + id + " encendida");
    }

    @Override
    public void turnOff() {
        isOn = false;
        isRecording = false;
        System.out.println("[PHILIPS CAMERA] " + id + " apagada");
    }
}
