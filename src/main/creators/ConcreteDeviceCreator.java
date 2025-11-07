package main.creators;

import main.devices.ISmartDevice;
import main.devices.impl.*;

/**
 * Implementacion concreta del Factory Method
 */
public class ConcreteDeviceCreator extends DeviceCreator {
    @Override
    public ISmartDevice createDevice(String brand, String type) {
        if (type.equalsIgnoreCase("Light")) {
            switch (brand.toLowerCase()) {
                case "philips": return new PhilipsLight();
                case "xiaomi": return new XiaomiLight();
                case "samsung": return new SamsungLight();
            }
        } else if (type.equalsIgnoreCase("Thermostat")) {
            switch (brand.toLowerCase()) {
                case "philips": return new PhilipsThermostat();
                case "xiaomi": return new XiaomiThermostat();
                case "samsung": return new SamsungThermostat();
            }
        } else if (type.equalsIgnoreCase("Camera")) {
            switch (brand.toLowerCase()) {
                case "philips": return new PhilipsCamera();
                case "xiaomi": return new XiaomiCamera();
                case "samsung": return new SamsungCamera();
            }
        }
        return null;
    }
}
