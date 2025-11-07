package com.smarthome.decorators;

import com.smarthome.devices.ISmartDevice;

// DECORATOR: Agrega verificacion de seguridad antes de cualquier operacion
public class SecurityDecorator extends DeviceDecorator {
    private boolean authorized;

    public SecurityDecorator(ISmartDevice device) {
        super(device);
        this.authorized = true; // En produccion se verificaria con un sistema de autenticacion
    }

    @Override
    public void turnOn() {
        if (authorized) {
            System.out.println("[SECURITY] Acceso autorizado para encender: " + decoratedDevice.getId());
            super.turnOn();
        } else {
            System.out.println("[SECURITY] Acceso denegado para: " + decoratedDevice.getId());
        }
    }

    @Override
    public void turnOff() {
        if (authorized) {
            System.out.println("[SECURITY] Acceso autorizado para apagar: " + decoratedDevice.getId());
            super.turnOff();
        } else {
            System.out.println("[SECURITY] Acceso denegado para: " + decoratedDevice.getId());
        }
    }

    public void setAuthorized(boolean authorized) {
        this.authorized = authorized;
    }
}
