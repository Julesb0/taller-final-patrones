package com.smarthome.adapters;

// Clase legacy que simula una API antigua de Xiaomi con metodos diferentes
public class LegacyXiaomiAPI {
    private String deviceId;
    private boolean powered;

    public LegacyXiaomiAPI(String deviceId) {
        this.deviceId = deviceId;
        this.powered = false;
    }

    public void powerUp() {
        powered = true;
        System.out.println("[LEGACY XIAOMI API] Device " + deviceId + " powered up");
    }

    public void powerDown() {
        powered = false;
        System.out.println("[LEGACY XIAOMI API] Device " + deviceId + " powered down");
    }

    public boolean isPowered() {
        return powered;
    }

    public String getDeviceId() {
        return deviceId;
    }
}
