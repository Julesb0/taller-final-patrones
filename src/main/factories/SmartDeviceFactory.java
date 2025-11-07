package main.factories;

import main.devices.Light;
import main.devices.Thermostat;
import main.devices.Camera;

/**
 * Patron ABSTRACT FACTORY
 * Define la interfaz para crear familias de dispositivos relacionados
 * sin especificar sus clases concretas
 */
public interface SmartDeviceFactory {
    Light createLight();
    Thermostat createThermostat();
    Camera createCamera();
    String getBrandName();
}
