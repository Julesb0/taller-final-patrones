# Documentacion de Patrones de Diseno

## 1. SINGLETON - ConfigManager

**Proposito:** Garantizar una unica instancia global del gestor de configuracion.

**Implementacion:**
\`\`\`java
public class ConfigManager {
    private static ConfigManager instance;
    
    private ConfigManager() {} // Constructor privado
    
    public static synchronized ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }
}
\`\`\`

**Uso en el sistema:** Gestiona configuracion global del sistema como nombre, version y modo debug.

---

## 2. ABSTRACT FACTORY - SmartDeviceFactory

**Proposito:** Crear familias completas de dispositivos por fabricante sin especificar clases concretas.

**Implementacion:**
\`\`\`java
public interface SmartDeviceFactory {
    Light createLight(String id);
    Thermostat createThermostat(String id);
    Camera createCamera(String id);
}

public class PhilipsFactory implements SmartDeviceFactory {
    public Light createLight(String id) { 
        return new PhilipsLight(id); 
    }
    // ...
}
\`\`\`

**Ventajas:**
- Agregar nuevos fabricantes es facil (crear nueva factory)
- Garantiza consistencia entre productos del mismo fabricante
- Aislamiento de codigo concreto

---

## 3. FACTORY METHOD - DeviceFactoryManager

**Proposito:** Proporcionar una interfaz para crear dispositivos sin especificar la clase exacta.

**Implementacion:**
\`\`\`java
public class DeviceFactoryManager {
    private static final Map<String, SmartDeviceFactory> factories = new HashMap<>();
    
    public static ISmartDevice createDevice(String manufacturer, String deviceType, String id) {
        SmartDeviceFactory factory = factories.get(manufacturer);
        // Logica de creacion
    }
}
\`\`\`

**Uso:** API REST usa este manager para crear dispositivos dinamicamente segun parametros HTTP.

---

## 4. ADAPTER - XiaomiLegacyAdapter / SamsungLegacyAdapter

**Proposito:** Convertir interfaces incompatibles en una interfaz estandar.

**Problema:** APIs legacy usan metodos diferentes:
- Xiaomi: `powerUp()`, `powerDown()`
- Samsung: `activate()`, `deactivate()`
- Estandar: `turnOn()`, `turnOff()`

**Solucion:**
\`\`\`java
public class XiaomiLegacyAdapter implements ISmartDevice {
    private LegacyXiaomiAPI legacyDevice;
    
    public void turnOn() {
        legacyDevice.powerUp(); // Adapta el metodo
    }
}
\`\`\`

**Ventaja:** Integracion transparente de sistemas legacy sin modificar codigo existente.

---

## 5. DECORATOR - LoggerDecorator, SecurityDecorator, EnergyMonitorDecorator

**Proposito:** Agregar responsabilidades a objetos dinamicamente sin modificar su codigo.

**Implementacion:**
\`\`\`java
public abstract class DeviceDecorator implements ISmartDevice {
    protected ISmartDevice decoratedDevice;
    
    public DeviceDecorator(ISmartDevice device) {
        this.decoratedDevice = device;
    }
}

public class LoggerDecorator extends DeviceDecorator {
    public void turnOn() {
        System.out.println("[LOG] Encendiendo dispositivo");
        super.turnOn();
    }
}
\`\`\`

**Decoradores implementados:**
1. **LoggerDecorator** - Registra operaciones con timestamp
2. **SecurityDecorator** - Verifica autorizacion antes de ejecutar
3. **EnergyMonitorDecorator** - Calcula consumo energetico

**Uso:** Se pueden combinar multiples decoradores:
\`\`\`java
ISmartDevice device = new PhilipsLight("light-1");
device = new LoggerDecorator(device);
device = new SecurityDecorator(device);
device = new EnergyMonitorDecorator(device);
\`\`\`

---

## 6. FACADE - SmartHomeFacade

**Proposito:** Proporcionar una interfaz simplificada para un subsistema complejo.

**Complejidad oculta:**
- Creacion de dispositivos (Factory)
- Aplicacion de decoradores
- Gestion de colecciones
- Modos de operacion

**Interfaz simplificada:**
\`\`\`java
public class SmartHomeFacade {
    public void turnOnAll() { /* ... */ }
    public void turnOffAll() { /* ... */ }
    public void activateSecurityMode() { /* ... */ }
    public void activateComfortMode() { /* ... */ }
}
\`\`\`

**Ventaja:** Cliente (REST API) no necesita conocer detalles internos del sistema.

---

## Diagrama de Flujo

\`\`\`
Cliente (Frontend)
    |
    v
REST API (DeviceController)
    |
    v
FACADE (SmartHomeFacade) <-- Simplifica acceso
    |
    +-- FACTORY METHOD (DeviceFactoryManager) <-- Decide que factory usar
    |       |
    |       +-- ABSTRACT FACTORY (PhilipsFactory, XiaomiFactory, etc)
    |               |
    |               +-- Crea dispositivos concretos
    |
    +-- ADAPTER (XiaomiLegacyAdapter) <-- Unifica interfaces
    |
    +-- DECORATOR (Logger, Security, Energy) <-- Agrega funcionalidades
    |
    +-- SINGLETON (ConfigManager) <-- Configuracion global
\`\`\`

## Beneficios del Sistema

1. **Extensibilidad:** Agregar nuevos fabricantes o tipos de dispositivos es sencillo
2. **Mantenibilidad:** Cada patron tiene responsabilidad unica
3. **Reutilizacion:** Decoradores y factories son reutilizables
4. **Testabilidad:** Interfaces facilitan testing con mocks
5. **Escalabilidad:** Arquitectura preparada para crecimiento
