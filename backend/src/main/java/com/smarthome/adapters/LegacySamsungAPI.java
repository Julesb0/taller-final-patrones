package com.smarthome.adapters;

// Clase legacy que simula una API antigua de Samsung con metodos diferentes
public class LegacySamsungAPI {
    private String id;
    private int state; // 0 = off, 1 = on

    public LegacySamsungAPI(String id) {
        this.id = id;
        this.state = 0;
    }

    public void activate() {
        state = 1;
        System.out.println("[LEGACY SAMSUNG API] Device " + id + " activated");
    }

    public void deactivate() {
        state = 0;
        System.out.println("[LEGACY SAMSUNG API] Device " + id + " deactivated");
    }

    public int getState() {
        return state;
    }

    public String getId() {
        return id;
    }
}
