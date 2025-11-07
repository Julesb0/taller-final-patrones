# SmartHome Control System

Sistema de gestion de dispositivos inteligentes desarrollado en Java que implementa multiples patrones de diseno de software.

## Patrones de Diseno Implementados

### 1. Abstract Factory
- **Ubicacion**: `factories/SmartDeviceFactory.java`
- **Proposito**: Crear familias de dispositivos (Philips, Xiaomi, Samsung) sin especificar clases concretas
- **Implementacion**: Cada fabrica crea luces, termostatos y camaras de su marca

### 2. Factory Method
- **Ubicacion**: `creators/DeviceCreator.java`
- **Proposito**: Permitir que subclases decidan que clase instanciar
- **Implementacion**: Creacion dinamica de dispositivos segun marca y tipo

### 3. Adapter
- **Ubicacion**: `adapters/`
- **Proposito**: Unificar interfaces de APIs legacy de diferentes fabricantes
- **Implementacion**: Adaptadores para Xiaomi y Samsung que convierten APIs propietarias a interfaz estandar

### 4. Decorator
- **Ubicacion**: `decorators/`
- **Proposito**: Anadir funcionalidades sin modificar clases originales
- **Implementacion**: 
  - LoggerDecorator: Registro de actividades
  - SecurityDecorator: Verificacion de seguridad
  - EnergyMonitorDecorator: Monitoreo de consumo energetico

### 5. Facade
- **Ubicacion**: `facade/SmartHomeFacade.java`
- **Proposito**: Simplificar la interaccion con el sistema complejo
- **Implementacion**: Interfaz unificada para gestionar todos los dispositivos

### 6. Singleton
- **Ubicacion**: `config/ConfigManager.java`
- **Proposito**: Garantizar una unica instancia de configuracion global
- **Implementacion**: Patron Singleton thread-safe con doble verificacion

## Estructura del Proyecto

\`\`\`
src/
├── main/
│   ├── Main.java
│   ├── config/
│   │   └── ConfigManager.java
│   ├── devices/
│   │   ├── ISmartDevice.java
│   │   ├── Light.java
│   │   ├── Thermostat.java
│   │   ├── Camera.java
│   │   └── impl/ (implementaciones concretas)
│   ├── factories/
│   │   ├── SmartDeviceFactory.java
│   │   ├── PhilipsFactory.java
│   │   ├── XiaomiFactory.java
│   │   └── SamsungFactory.java
│   ├── creators/
│   │   ├── DeviceCreator.java
│   │   └── ConcreteDeviceCreator.java
│   ├── adapters/
│   │   ├── XiaomiDeviceAdapter.java
│   │   └── SamsungDeviceAdapter.java
│   ├── decorators/
│   │   ├── DeviceDecorator.java
│   │   ├── LoggerDecorator.java
│   │   ├── SecurityDecorator.java
│   │   └── EnergyMonitorDecorator.java
│   ├── facade/
│   │   └── SmartHomeFacade.java
│   └── ui/
│       └── SmartHomeUI.java
\`\`\`

## Arquitectura del Sistema

### Diagrama de Capas

El sistema se organiza en las siguientes capas:

1. **Capa de Presentacion (UI Layer)**
   - `SmartHomeUI.java`: Interfaz grafica Swing
   - Comunicacion con la capa de fachada

2. **Capa de Fachada (Facade Layer)**
   - `SmartHomeFacade.java`: Punto de entrada unificado
   - Simplifica operaciones complejas

3. **Capa de Logica de Negocio (Business Logic Layer)**
   - Decoradores: Funcionalidades adicionales
   - Fabricas: Creacion de dispositivos
   - Creadores: Instanciacion dinamica

4. **Capa de Adaptadores (Adapter Layer)**
   - Adaptadores para APIs legacy
   - Normalizacion de interfaces

5. **Capa de Dispositivos (Device Layer)**
   - Interfaces y implementaciones concretas
   - Dispositivos de diferentes fabricantes

6. **Capa de Configuracion (Configuration Layer)**
   - `ConfigManager.java`: Configuracion global singleton

### Flujo de Datos

\`\`\`
Usuario → UI → Facade → Decorator → Factory/Creator → Adapter → Device
                ↓                                                   ↓
          ConfigManager ←←←←←←←←←←←←←←←←←←←←←←←←←←←←←←←←←←←←←←←←
\`\`\`

### Dependencias entre Componentes

- **UI** depende de **Facade**
- **Facade** depende de **Decorators**, **Factories** y **ConfigManager**
- **Decorators** envuelven **Devices**
- **Factories** crean **Devices** (a traves de **Adapters** si es necesario)
- **Adapters** convierten APIs legacy a **ISmartDevice**
- **ConfigManager** es accedido por multiples componentes

## Caracteristicas

- Interfaz grafica intuitiva con Swing
- Soporte para multiples fabricantes (Philips, Xiaomi, Samsung)
- Tres tipos de dispositivos (Luz, Termostato, Camara)
- Funcionalidades adicionales mediante decoradores
- Modos predefinidos (Seguridad, Confort)
- Consola de sistema en tiempo real
- Gestion centralizada de dispositivos

## Compilacion y Ejecucion

### Compilar
\`\`\`bash
javac -d bin src/main/**/*.java
\`\`\`

### Ejecutar
\`\`\`bash
java -cp bin main.Main
\`\`\`

## Uso de la Aplicacion

1. **Agregar dispositivos**: Seleccione marca, tipo y caracteristicas adicionales
2. **Control individual**: Seleccione un dispositivo y use los botones de control
3. **Acciones globales**: Active/desactive todos los dispositivos o use modos predefinidos
4. **Monitoreo**: Observe la consola para ver el registro de actividades

## Buenas Practicas Implementadas

- Codigo limpio y bien documentado
- Separacion de responsabilidades
- Interfaces para abstracciones
- Encapsulamiento adecuado
- Nomenclatura descriptiva
- Sin uso de caracteres especiales en codigo
- Patron MVC en la interfaz grafica
- Thread-safety en Singleton

## Caso de Estudio

Sistema SmartHome que gestiona dispositivos inteligentes de diferentes fabricantes, cada uno con APIs distintas. Los patrones de diseno permiten:

- **Escalabilidad**: Facil agregar nuevos fabricantes y dispositivos
- **Mantenibilidad**: Codigo organizado y modular
- **Flexibilidad**: Funcionalidades adicionales sin modificar codigo existente
- **Simplicidad**: Interfaz unificada para operaciones complejas

## Autor

Proyecto desarrollado para la asignatura de Patrones de Software
