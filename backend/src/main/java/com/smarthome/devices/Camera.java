package com.smarthome.devices;

public abstract class Camera implements ISmartDevice {
    protected String id;
    protected String manufacturer;
    protected boolean isOn;
    protected boolean isRecording;

    public Camera(String id, String manufacturer) {
        this.id = id;
        this.manufacturer = manufacturer;
        this.isOn = false;
        this.isRecording = false;
    }

    public void startRecording() {
        if (isOn) {
            isRecording = true;
        }
    }

    public void stopRecording() {
        isRecording = false;
    }

    public boolean isRecording() {
        return isRecording;
    }

    @Override
    public String getDeviceType() {
        return "Camera";
    }

    @Override
    public String getManufacturer() {
        return manufacturer;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getStatus() {
        String status = isOn ? "ON" : "OFF";
        if (isRecording) {
            status += " (Recording)";
        }
        return status;
    }
}
