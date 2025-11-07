package com.smarthome.facade;

import com.smarthome.devices.ISmartDevice;
import com.smarthome.devices.Light;
import com.smarthome.devices.Thermostat;
import com.smarthome.devices.Camera;
import com.smarthome.factories.DeviceFactoryManager;
import com.smarthome.decorators.LoggerDecorator;
import com.smarthome.decorators.SecurityDecorator;
import com.smarthome.decorators.EnergyMonitorDecorator;
import java.util.ArrayList;
import java.util.List;

// FACADE PATTERN: Proporciona una interfaz simplificada para controlar todo el sistema
public class SmartHomeFacade {
    private List<ISmartDevice> devices;

    public SmartHomeFacade() {
        this.devices = new ArrayList<>();
    }

    // Agrega un dispositivo al sistema con todos los decoradores
    public ISmartDevice addDevice(String manufacturer, String deviceType, String id, 
                                   boolean withLogger, boolean withSecurity, boolean withEnergyMonitor) {
        ISmartDevice device = DeviceFactoryManager.createDevice(manufacturer, deviceType, id);
        
        if (withLogger) {
            device = new LoggerDecorator(device);
        }
        if (withSecurity) {
            device = new SecurityDecorator(device);
        }
        if (withEnergyMonitor) {
            device = new EnergyMonitorDecorator(device);
        }
        
        devices.add(device);
        System.out.println("[FACADE] Dispositivo agregado: " + id + " (" + manufacturer + " " + deviceType + ")");
        return device;
    }

    // Enciende todos los dispositivos
    public void turnOnAll() {
        System.out.println("\n[FACADE] Encendiendo todos los dispositivos...");
        for (ISmartDevice device : devices) {
            device.turnOn();
        }
    }

    // Apaga todos los dispositivos
    public void turnOffAll() {
        System.out.println("\n[FACADE] Apagando todos los dispositivos...");
        for (ISmartDevice device : devices) {
            device.turnOff();
        }
    }

    // Modo seguridad: solo camaras encendidas
    public void activateSecurityMode() {
        System.out.println("\n[FACADE] Activando modo seguridad...");
        for (ISmartDevice device : devices) {
            if (device.getDeviceType().equals("Camera")) {
                device.turnOn();
            } else {
                device.turnOff();
            }
        }
    }

    // Modo confort: luces y termostatos encendidos
    public void activateComfortMode() {
        System.out.println("\n[FACADE] Activando modo confort...");
        for (ISmartDevice device : devices) {
            if (device.getDeviceType().equals("Light") || device.getDeviceType().equals("Thermostat")) {
                device.turnOn();
            }
        }
    }

    // Obtiene el estado de todos los dispositivos
    public List<DeviceStatus> getAllDevicesStatus() {
        List<DeviceStatus> statusList = new ArrayList<>();
        for (ISmartDevice device : devices) {
            statusList.add(new DeviceStatus(
                device.getId(),
                device.getDeviceType(),
                device.getManufacturer(),
                device.getStatus()
            ));
        }
        return statusList;
    }

    public List<ISmartDevice> getDevices() {
        return devices;
    }

    // Clase interna para representar el estado de un dispositivo
    public static class DeviceStatus {
        public String id;
        public String type;
        public String manufacturer;
        public String status;

        public DeviceStatus(String id, String type, String manufacturer, String status) {
            this.id = id;
            this.type = type;
            this.manufacturer = manufacturer;
            this.status = status;
        }
    }
}
