package main.factories;

import main.devices.Light;
import main.devices.Thermostat;
import main.devices.Camera;
import main.devices.impl.SamsungLight;
import main.devices.impl.SamsungThermostat;
import main.devices.impl.SamsungCamera;

/**
 * Fabrica concreta para dispositivos Samsung
 */
public class SamsungFactory implements SmartDeviceFactory {
    @Override
    public Light createLight() {
        return new SamsungLight();
    }
    
    @Override
    public Thermostat createThermostat() {
        return new SamsungThermostat();
    }
    
    @Override
    public Camera createCamera() {
        return new SamsungCamera();
    }
    
    @Override
    public String getBrandName() {
        return "Samsung";
    }
}
