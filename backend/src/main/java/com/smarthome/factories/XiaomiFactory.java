package com.smarthome.factories;

import com.smarthome.devices.Light;
import com.smarthome.devices.Thermostat;
import com.smarthome.devices.Camera;
import com.smarthome.devices.impl.XiaomiLight;
import com.smarthome.devices.impl.XiaomiThermostat;
import com.smarthome.devices.impl.XiaomiCamera;

// ABSTRACT FACTORY: Fabrica concreta para dispositivos Xiaomi
public class XiaomiFactory implements SmartDeviceFactory {
    @Override
    public Light createLight(String id) {
        return new XiaomiLight(id);
    }

    @Override
    public Thermostat createThermostat(String id) {
        return new XiaomiThermostat(id);
    }

    @Override
    public Camera createCamera(String id) {
        return new XiaomiCamera(id);
    }

    @Override
    public String getManufacturerName() {
        return "Xiaomi";
    }
}
