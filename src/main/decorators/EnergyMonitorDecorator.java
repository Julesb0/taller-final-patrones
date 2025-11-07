package main.decorators;

import main.devices.ISmartDevice;

/**
 * Decorador que anade monitoreo de consumo energetico
 */
public class EnergyMonitorDecorator extends DeviceDecorator {
    private double energyConsumption;
    private boolean monitoring;
    
    public EnergyMonitorDecorator(ISmartDevice device) {
        super(device);
        this.energyConsumption = 0.0;
        this.monitoring = true;
    }
    
    @Override
    public void turnOn() {
        super.turnOn();
        if (monitoring) {
            energyConsumption += 0.5;
            System.out.println("[ENERGY] Consumo actual: " + energyConsumption + " kWh");
        }
    }
    
    @Override
    public void turnOff() {
        super.turnOff();
        if (monitoring) {
            System.out.println("[ENERGY] Consumo total: " + energyConsumption + " kWh");
        }
    }
    
    @Override
    public String getBrand() {
        return wrappedDevice.getBrand() + " [Energy Monitor]";
    }
    
    public double getEnergyConsumption() {
        return energyConsumption;
    }
}
