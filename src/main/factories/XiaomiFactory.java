package main.factories;

import main.devices.Light;
import main.devices.Thermostat;
import main.devices.Camera;
import main.devices.impl.XiaomiLight;
import main.devices.impl.XiaomiThermostat;
import main.devices.impl.XiaomiCamera;

/**
 * Fabrica concreta para dispositivos Xiaomi
 */
public class XiaomiFactory implements SmartDeviceFactory {
    @Override
    public Light createLight() {
        return new XiaomiLight();
    }
    
    @Override
    public Thermostat createThermostat() {
        return new XiaomiThermostat();
    }
    
    @Override
    public Camera createCamera() {
        return new XiaomiCamera();
    }
    
    @Override
    public String getBrandName() {
        return "Xiaomi";
    }
}
