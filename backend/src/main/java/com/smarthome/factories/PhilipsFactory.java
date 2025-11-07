package com.smarthome.factories;

import com.smarthome.devices.Light;
import com.smarthome.devices.Thermostat;
import com.smarthome.devices.Camera;
import com.smarthome.devices.impl.PhilipsLight;
import com.smarthome.devices.impl.PhilipsThermostat;
import com.smarthome.devices.impl.PhilipsCamera;

// ABSTRACT FACTORY: Fabrica concreta para dispositivos Philips
public class PhilipsFactory implements SmartDeviceFactory {
    @Override
    public Light createLight(String id) {
        return new PhilipsLight(id);
    }

    @Override
    public Thermostat createThermostat(String id) {
        return new PhilipsThermostat(id);
    }

    @Override
    public Camera createCamera(String id) {
        return new PhilipsCamera(id);
    }

    @Override
    public String getManufacturerName() {
        return "Philips";
    }
}
