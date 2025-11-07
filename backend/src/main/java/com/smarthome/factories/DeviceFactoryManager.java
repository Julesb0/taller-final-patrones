package com.smarthome.factories;

import com.smarthome.devices.ISmartDevice;
import java.util.HashMap;
import java.util.Map;

// FACTORY METHOD PATTERN: Permite crear dispositivos sin especificar la clase exacta
public class DeviceFactoryManager {
    private static final Map<String, SmartDeviceFactory> factories = new HashMap<>();

    static {
        factories.put("Philips", new PhilipsFactory());
        factories.put("Xiaomi", new XiaomiFactory());
        factories.put("Samsung", new SamsungFactory());
    }

    public static ISmartDevice createDevice(String manufacturer, String deviceType, String id) {
        SmartDeviceFactory factory = factories.get(manufacturer);
        if (factory == null) {
            throw new IllegalArgumentException("Fabricante no soportado: " + manufacturer);
        }

        switch (deviceType.toLowerCase()) {
            case "light":
                return factory.createLight(id);
            case "thermostat":
                return factory.createThermostat(id);
            case "camera":
                return factory.createCamera(id);
            default:
                throw new IllegalArgumentException("Tipo de dispositivo no soportado: " + deviceType);
        }
    }

    public static SmartDeviceFactory getFactory(String manufacturer) {
        return factories.get(manufacturer);
    }
}
