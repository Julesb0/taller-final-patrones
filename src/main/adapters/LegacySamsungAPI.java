package main.adapters;

/**
 * Simula una API legacy de Samsung con metodos diferentes
 */
public class LegacySamsungAPI {
    private String name;
    private String state;
    
    public LegacySamsungAPI(String name) {
        this.name = name;
        this.state = "OFF";
    }
    
    public void activate() {
        state = "ON";
        System.out.println("[Samsung Legacy API] " + name + " activated");
    }
    
    public void deactivate() {
        state = "OFF";
        System.out.println("[Samsung Legacy API] " + name + " deactivated");
    }
    
    public String getState() {
        return state;
    }
}
