package com.smarthome.factories;

import com.smarthome.devices.Light;
import com.smarthome.devices.Thermostat;
import com.smarthome.devices.Camera;

// ABSTRACT FACTORY PATTERN: Define una interfaz para crear familias de dispositivos relacionados
public interface SmartDeviceFactory {
    Light createLight(String id);
    Thermostat createThermostat(String id);
    Camera createCamera(String id);
    String getManufacturerName();
}
