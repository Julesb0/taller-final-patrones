package main.devices;

/**
 * Dispositivo: Luz Inteligente
 */
public abstract class Light implements ISmartDevice {
    protected boolean isOn;
    protected String brand;
    protected int brightness;
    
    public Light(String brand) {
        this.brand = brand;
        this.isOn = false;
        this.brightness = 0;
    }
    
    @Override
    public void turnOn() {
        isOn = true;
        brightness = 100;
        System.out.println("[" + brand + " Light] Encendida al 100%");
    }
    
    @Override
    public void turnOff() {
        isOn = false;
        brightness = 0;
        System.out.println("[" + brand + " Light] Apagada");
    }
    
    @Override
    public String getStatus() {
        return isOn ? "Encendida (" + brightness + "%)" : "Apagada";
    }
    
    @Override
    public String getDeviceType() {
        return "Luz";
    }
    
    @Override
    public String getBrand() {
        return brand;
    }
    
    public void setBrightness(int brightness) {
        this.brightness = Math.max(0, Math.min(100, brightness));
        System.out.println("[" + brand + " Light] Brillo ajustado a " + this.brightness + "%");
    }
}
