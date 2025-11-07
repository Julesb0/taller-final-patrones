package com.smarthome.factories;

import com.smarthome.devices.Light;
import com.smarthome.devices.Thermostat;
import com.smarthome.devices.Camera;
import com.smarthome.devices.impl.SamsungLight;
import com.smarthome.devices.impl.SamsungThermostat;
import com.smarthome.devices.impl.SamsungCamera;

// ABSTRACT FACTORY: Fabrica concreta para dispositivos Samsung
public class SamsungFactory implements SmartDeviceFactory {
    @Override
    public Light createLight(String id) {
        return new SamsungLight(id);
    }

    @Override
    public Thermostat createThermostat(String id) {
        return new SamsungThermostat(id);
    }

    @Override
    public Camera createCamera(String id) {
        return new SamsungCamera(id);
    }

    @Override
    public String getManufacturerName() {
        return "Samsung";
    }
}
