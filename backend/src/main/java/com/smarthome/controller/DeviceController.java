package com.smarthome.controller;

import com.smarthome.devices.ISmartDevice;
import com.smarthome.facade.SmartHomeFacade;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/devices")
@CrossOrigin(origins = "*")
public class DeviceController {
    private SmartHomeFacade facade;

    public DeviceController() {
        this.facade = new SmartHomeFacade();
        initializeDefaultDevices();
    }

    private void initializeDefaultDevices() {
        // Dispositivos Philips con diferentes decoradores
        facade.addDevice("Philips", "Light", "Living Room Light", true, false, true);
        facade.addDevice("Philips", "Thermostat", "Main Thermostat", true, false, true);
        
        // Dispositivos Xiaomi
        facade.addDevice("Xiaomi", "Light", "Bedroom Light", true, true, false);
        facade.addDevice("Xiaomi", "Camera", "Front Door Camera", true, true, false);
        
        // Dispositivos Samsung
        facade.addDevice("Samsung", "Light", "Kitchen Light", false, false, true);
        facade.addDevice("Samsung", "Camera", "Backyard Camera", true, true, false);
    }

    @GetMapping
    public List<SmartHomeFacade.DeviceStatus> getAllDevices() {
        return facade.getAllDevicesStatus();
    }

    @PostMapping
    public Map<String, Object> addDevice(@RequestBody Map<String, String> request) {
        String manufacturer = request.get("manufacturer");
        String deviceType = request.get("deviceType");
        String id = request.get("id");
        
        ISmartDevice device = facade.addDevice(manufacturer, deviceType, id, true, false, true);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("device", new SmartHomeFacade.DeviceStatus(
            device.getId(),
            device.getDeviceType(),
            device.getManufacturer(),
            device.getStatus()
        ));
        return response;
    }

    @PostMapping("/{deviceId}/on")
    public Map<String, Object> turnOnDevice(@PathVariable String deviceId) {
        ISmartDevice device = findDevice(deviceId);
        if (device != null) {
            device.turnOn();
            return createResponse(true, "Device turned on", device);
        }
        return createResponse(false, "Device not found", null);
    }

    @PostMapping("/{deviceId}/off")
    public Map<String, Object> turnOffDevice(@PathVariable String deviceId) {
        ISmartDevice device = findDevice(deviceId);
        if (device != null) {
            device.turnOff();
            return createResponse(true, "Device turned off", device);
        }
        return createResponse(false, "Device not found", null);
    }

    @PostMapping("/all/on")
    public Map<String, Object> turnOnAll() {
        facade.turnOnAll();
        return createResponse(true, "All devices turned on", null);
    }

    @PostMapping("/all/off")
    public Map<String, Object> turnOffAll() {
        facade.turnOffAll();
        return createResponse(true, "All devices turned off", null);
    }

    @PostMapping("/mode/security")
    public Map<String, Object> activateSecurityMode() {
        facade.activateSecurityMode();
        return createResponse(true, "Security mode activated", null);
    }

    @PostMapping("/mode/comfort")
    public Map<String, Object> activateComfortMode() {
        facade.activateComfortMode();
        return createResponse(true, "Comfort mode activated", null);
    }

    private ISmartDevice findDevice(String deviceId) {
        for (ISmartDevice device : facade.getDevices()) {
            if (device.getId().equals(deviceId)) {
                return device;
            }
        }
        return null;
    }

    private Map<String, Object> createResponse(boolean success, String message, ISmartDevice device) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", success);
        response.put("message", message);
        if (device != null) {
            response.put("device", new SmartHomeFacade.DeviceStatus(
                device.getId(),
                device.getDeviceType(),
                device.getManufacturer(),
                device.getStatus()
            ));
        }
        return response;
    }
}
