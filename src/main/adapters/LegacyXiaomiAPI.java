package main.adapters;

/**
 * Simula una API legacy de Xiaomi con metodos diferentes
 */
public class LegacyXiaomiAPI {
    private String deviceId;
    private boolean powered;
    
    public LegacyXiaomiAPI(String deviceId) {
        this.deviceId = deviceId;
        this.powered = false;
    }
    
    public void powerUp() {
        powered = true;
        System.out.println("[Xiaomi Legacy API] Device " + deviceId + " powered up");
    }
    
    public void powerDown() {
        powered = false;
        System.out.println("[Xiaomi Legacy API] Device " + deviceId + " powered down");
    }
    
    public boolean isPowered() {
        return powered;
    }
}
