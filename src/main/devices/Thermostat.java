package main.devices;

/**
 * Dispositivo: Termostato Inteligente
 */
public abstract class Thermostat implements ISmartDevice {
    protected boolean isOn;
    protected String brand;
    protected int temperature;
    
    public Thermostat(String brand) {
        this.brand = brand;
        this.isOn = false;
        this.temperature = 22;
    }
    
    @Override
    public void turnOn() {
        isOn = true;
        System.out.println("[" + brand + " Thermostat] Encendido a " + temperature + "C");
    }
    
    @Override
    public void turnOff() {
        isOn = false;
        System.out.println("[" + brand + " Thermostat] Apagado");
    }
    
    @Override
    public String getStatus() {
        return isOn ? "Encendido (" + temperature + "C)" : "Apagado";
    }
    
    @Override
    public String getDeviceType() {
        return "Termostato";
    }
    
    @Override
    public String getBrand() {
        return brand;
    }
    
    public void setTemperature(int temp) {
        this.temperature = Math.max(16, Math.min(30, temp));
        System.out.println("[" + brand + " Thermostat] Temperatura ajustada a " + this.temperature + "C");
    }
}
