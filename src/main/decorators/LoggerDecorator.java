package main.decorators;

import main.devices.ISmartDevice;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Decorador que anade logging a las operaciones del dispositivo
 */
public class LoggerDecorator extends DeviceDecorator {
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    public LoggerDecorator(ISmartDevice device) {
        super(device);
    }
    
    @Override
    public void turnOn() {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.println("[LOG " + timestamp + "] Encendiendo " + 
                          wrappedDevice.getDeviceType() + " - " + wrappedDevice.getBrand());
        super.turnOn();
    }
    
    @Override
    public void turnOff() {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.println("[LOG " + timestamp + "] Apagando " + 
                          wrappedDevice.getDeviceType() + " - " + wrappedDevice.getBrand());
        super.turnOff();
    }
    
    @Override
    public String getBrand() {
        return wrappedDevice.getBrand() + " [Logged]";
    }
}
