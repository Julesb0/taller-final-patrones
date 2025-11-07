package main.devices;

/**
 * Dispositivo: Camara de Seguridad
 */
public abstract class Camera implements ISmartDevice {
    protected boolean isOn;
    protected String brand;
    protected boolean recording;
    
    public Camera(String brand) {
        this.brand = brand;
        this.isOn = false;
        this.recording = false;
    }
    
    @Override
    public void turnOn() {
        isOn = true;
        System.out.println("[" + brand + " Camera] Encendida");
    }
    
    @Override
    public void turnOff() {
        isOn = false;
        recording = false;
        System.out.println("[" + brand + " Camera] Apagada");
    }
    
    @Override
    public String getStatus() {
        if (!isOn) return "Apagada";
        return recording ? "Grabando" : "Activa";
    }
    
    @Override
    public String getDeviceType() {
        return "Camara";
    }
    
    @Override
    public String getBrand() {
        return brand;
    }
    
    public void startRecording() {
        if (isOn) {
            recording = true;
            System.out.println("[" + brand + " Camera] Iniciando grabacion");
        }
    }
    
    public void stopRecording() {
        recording = false;
        System.out.println("[" + brand + " Camera] Deteniendo grabacion");
    }
}
