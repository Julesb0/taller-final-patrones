package com.smarthome.decorators;

import com.smarthome.devices.ISmartDevice;

// DECORATOR: Monitorea el consumo energetico de dispositivos
public class EnergyMonitorDecorator extends DeviceDecorator {
    private double energyConsumption;
    private long lastOnTime;

    public EnergyMonitorDecorator(ISmartDevice device) {
        super(device);
        this.energyConsumption = 0.0;
        this.lastOnTime = 0;
    }

    @Override
    public void turnOn() {
        lastOnTime = System.currentTimeMillis();
        System.out.println("[ENERGY MONITOR] Iniciando medicion para: " + decoratedDevice.getId());
        super.turnOn();
    }

    @Override
    public void turnOff() {
        if (lastOnTime > 0) {
            long duration = System.currentTimeMillis() - lastOnTime;
            double consumption = (duration / 1000.0) * 0.1; // Simulacion: 0.1 kWh por segundo
            energyConsumption += consumption;
            System.out.println("[ENERGY MONITOR] Dispositivo " + decoratedDevice.getId() + 
                             " consumio " + String.format("%.2f", consumption) + " kWh");
        }
        super.turnOff();
    }

    public double getTotalEnergyConsumption() {
        return energyConsumption;
    }

    @Override
    public String getStatus() {
        return super.getStatus() + " | Consumo total: " + String.format("%.2f", energyConsumption) + " kWh";
    }
}
