package main.factories;

import main.devices.Light;
import main.devices.Thermostat;
import main.devices.Camera;
import main.devices.impl.PhilipsLight;
import main.devices.impl.PhilipsThermostat;
import main.devices.impl.PhilipsCamera;

/**
 * Fabrica concreta para dispositivos Philips
 */
public class PhilipsFactory implements SmartDeviceFactory {
    @Override
    public Light createLight() {
        return new PhilipsLight();
    }
    
    @Override
    public Thermostat createThermostat() {
        return new PhilipsThermostat();
    }
    
    @Override
    public Camera createCamera() {
        return new PhilipsCamera();
    }
    
    @Override
    public String getBrandName() {
        return "Philips";
    }
}
