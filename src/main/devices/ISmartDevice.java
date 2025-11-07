package main.devices;

/**
 * Interfaz base para todos los dispositivos inteligentes
 */
public interface ISmartDevice {
    void turnOn();
    void turnOff();
    String getStatus();
    String getDeviceType();
    String getBrand();
}
