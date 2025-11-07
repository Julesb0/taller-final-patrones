package com.smarthome.decorators;

import com.smarthome.devices.ISmartDevice;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// DECORATOR: Agrega funcionalidad de logging a cualquier dispositivo
public class LoggerDecorator extends DeviceDecorator {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public LoggerDecorator(ISmartDevice device) {
        super(device);
    }

    @Override
    public void turnOn() {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.println("[LOG " + timestamp + "] Encendiendo dispositivo: " + decoratedDevice.getId());
        super.turnOn();
    }

    @Override
    public void turnOff() {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.println("[LOG " + timestamp + "] Apagando dispositivo: " + decoratedDevice.getId());
        super.turnOff();
    }
}
