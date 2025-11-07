package main.decorators;

import main.devices.ISmartDevice;

/**
 * Decorador que anade verificacion de seguridad a las operaciones
 */
public class SecurityDecorator extends DeviceDecorator {
    private boolean securityEnabled;
    private String securityCode;
    
    public SecurityDecorator(ISmartDevice device) {
        super(device);
        this.securityEnabled = true;
        this.securityCode = "1234";
    }
    
    @Override
    public void turnOn() {
        if (securityEnabled) {
            System.out.println("[SECURITY] Verificando permisos para " + 
                              wrappedDevice.getDeviceType() + "...");
            System.out.println("[SECURITY] Acceso concedido");
        }
        super.turnOn();
    }
    
    @Override
    public void turnOff() {
        if (securityEnabled) {
            System.out.println("[SECURITY] Verificando permisos para " + 
                              wrappedDevice.getDeviceType() + "...");
            System.out.println("[SECURITY] Acceso concedido");
        }
        super.turnOff();
    }
    
    @Override
    public String getBrand() {
        return wrappedDevice.getBrand() + " [Secured]";
    }
    
    public void setSecurityEnabled(boolean enabled) {
        this.securityEnabled = enabled;
    }
}
