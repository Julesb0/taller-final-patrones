package main.ui;

import main.facade.SmartHomeFacade;
import main.devices.ISmartDevice;
import main.config.ConfigManager;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * Interfaz grafica principal del sistema SmartHome
 */
public class SmartHomeUI extends JFrame {
    private SmartHomeFacade facade;
    private ConfigManager config;
    
    // Componentes de la interfaz
    private JComboBox<String> brandComboBox;
    private JComboBox<String> deviceTypeComboBox;
    private JCheckBox loggingCheckBox;
    private JCheckBox securityCheckBox;
    private JCheckBox energyCheckBox;
    private DefaultListModel<String> deviceListModel;
    private JList<String> deviceList;
    private JTextArea consoleArea;
    private JLabel statusLabel;
    private JLabel deviceCountLabel;
    
    public SmartHomeUI() {
        facade = new SmartHomeFacade();
        config = ConfigManager.getInstance();
        
        initializeUI();
        redirectSystemOut();
    }
    
    private void initializeUI() {
        setTitle("SmartHome Control System - v1.0");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        
        // Panel superior - Informacion del sistema
        add(createHeaderPanel(), BorderLayout.NORTH);
        
        // Panel central - Contenido principal
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setLeftComponent(createControlPanel());
        splitPane.setRightComponent(createDevicePanel());
        splitPane.setDividerLocation(450);
        add(splitPane, BorderLayout.CENTER);
        
        // Panel inferior - Consola
        add(createConsolePanel(), BorderLayout.SOUTH);
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.setBackground(new Color(45, 52, 54));
        
        JLabel titleLabel = new JLabel("Sistema de Gestion de Dispositivos Inteligentes");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        statusLabel = new JLabel("Estado: Sistema Iniciado");
        statusLabel.setForeground(new Color(46, 213, 115));
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        deviceCountLabel = new JLabel("Dispositivos: 0");
        deviceCountLabel.setForeground(Color.WHITE);
        deviceCountLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        infoPanel.setBackground(new Color(45, 52, 54));
        infoPanel.add(statusLabel);
        infoPanel.add(new JLabel("  |  "));
        infoPanel.add(deviceCountLabel);
        
        panel.add(titleLabel, BorderLayout.CENTER);
        panel.add(infoPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new TitledBorder("Panel de Control"));
        
        // Panel de agregar dispositivos
        JPanel addDevicePanel = new JPanel(new GridBagLayout());
        addDevicePanel.setBorder(new TitledBorder("Agregar Dispositivo"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Marca
        gbc.gridx = 0; gbc.gridy = 0;
        addDevicePanel.add(new JLabel("Marca:"), gbc);
        gbc.gridx = 1;
        brandComboBox = new JComboBox<>(new String[]{"Philips", "Xiaomi", "Samsung"});
        addDevicePanel.add(brandComboBox, gbc);
        
        // Tipo de dispositivo
        gbc.gridx = 0; gbc.gridy = 1;
        addDevicePanel.add(new JLabel("Tipo:"), gbc);
        gbc.gridx = 1;
        deviceTypeComboBox = new JComboBox<>(new String[]{"Luz", "Termostato", "Camara"});
        addDevicePanel.add(deviceTypeComboBox, gbc);
        
        // Decoradores
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        addDevicePanel.add(new JLabel("Caracteristicas adicionales:"), gbc);
        
        gbc.gridy = 3;
        loggingCheckBox = new JCheckBox("Registro de actividad (Logger)");
        addDevicePanel.add(loggingCheckBox, gbc);
        
        gbc.gridy = 4;
        securityCheckBox = new JCheckBox("Seguridad adicional (Security)");
        addDevicePanel.add(securityCheckBox, gbc);
        
        gbc.gridy = 5;
        energyCheckBox = new JCheckBox("Monitor de energia (Energy)");
        addDevicePanel.add(energyCheckBox, gbc);
        
        // Boton agregar
        gbc.gridy = 6;
        JButton addButton = new JButton("Agregar Dispositivo");
        addButton.setBackground(new Color(46, 213, 115));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.addActionListener(e -> addDevice());
        addDevicePanel.add(addButton, gbc);
        
        // Panel de acciones globales
        JPanel actionsPanel = new JPanel(new GridLayout(6, 1, 5, 5));
        actionsPanel.setBorder(new TitledBorder("Acciones Globales"));
        
        JButton activateAllBtn = createActionButton("Activar Todos", new Color(52, 152, 219));
        activateAllBtn.addActionListener(e -> facade.activateAllDevices());
        actionsPanel.add(activateAllBtn);
        
        JButton deactivateAllBtn = createActionButton("Desactivar Todos", new Color(231, 76, 60));
        deactivateAllBtn.addActionListener(e -> facade.deactivateAllDevices());
        actionsPanel.add(deactivateAllBtn);
        
        JButton securityModeBtn = createActionButton("Modo Seguridad", new Color(155, 89, 182));
        securityModeBtn.addActionListener(e -> facade.activateSecurityMode());
        actionsPanel.add(securityModeBtn);
        
        JButton comfortModeBtn = createActionButton("Modo Confort", new Color(241, 196, 15));
        comfortModeBtn.addActionListener(e -> facade.activateComfortMode());
        actionsPanel.add(comfortModeBtn);
        
        JButton refreshBtn = createActionButton("Actualizar Lista", new Color(52, 73, 94));
        refreshBtn.addActionListener(e -> updateDeviceList());
        actionsPanel.add(refreshBtn);
        
        JButton clearBtn = createActionButton("Limpiar Todo", new Color(149, 165, 166));
        clearBtn.addActionListener(e -> clearAllDevices());
        actionsPanel.add(clearBtn);
        
        panel.add(addDevicePanel, BorderLayout.NORTH);
        panel.add(actionsPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createDevicePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new TitledBorder("Dispositivos Registrados"));
        
        deviceListModel = new DefaultListModel<>();
        deviceList = new JList<>(deviceListModel);
        deviceList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        deviceList.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(deviceList);
        
        // Panel de acciones de dispositivo individual
        JPanel deviceActionsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton turnOnBtn = new JButton("Encender");
        turnOnBtn.setBackground(new Color(46, 213, 115));
        turnOnBtn.setForeground(Color.WHITE);
        turnOnBtn.addActionListener(e -> controlDevice(true));
        
        JButton turnOffBtn = new JButton("Apagar");
        turnOffBtn.setBackground(new Color(231, 76, 60));
        turnOffBtn.setForeground(Color.WHITE);
        turnOffBtn.addActionListener(e -> controlDevice(false));
        
        JButton removeBtn = new JButton("Eliminar");
        removeBtn.setBackground(new Color(149, 165, 166));
        removeBtn.setForeground(Color.WHITE);
        removeBtn.addActionListener(e -> removeDevice());
        
        deviceActionsPanel.add(turnOnBtn);
        deviceActionsPanel.add(turnOffBtn);
        deviceActionsPanel.add(removeBtn);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(deviceActionsPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createConsolePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new TitledBorder("Consola de Sistema"));
        panel.setPreferredSize(new Dimension(0, 150));
        
        consoleArea = new JTextArea();
        consoleArea.setEditable(false);
        consoleArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        consoleArea.setBackground(Color.BLACK);
        consoleArea.setForeground(new Color(0, 255, 0));
        
        JScrollPane scrollPane = new JScrollPane(consoleArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JButton createActionButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        return button;
    }
    
    private void addDevice() {
        String brand = (String) brandComboBox.getSelectedItem();
        String type = (String) deviceTypeComboBox.getSelectedItem();
        boolean logging = loggingCheckBox.isSelected();
        boolean security = securityCheckBox.isSelected();
        boolean energy = energyCheckBox.isSelected();
        
        facade.setFactory(brand);
        
        ISmartDevice device = null;
        switch (type) {
            case "Luz":
                device = facade.addLight(logging, security);
                break;
            case "Termostato":
                device = facade.addThermostat(logging, energy);
                break;
            case "Camara":
                device = facade.addCamera(security, logging);
                break;
        }
        
        updateDeviceList();
        statusLabel.setText("Estado: Dispositivo agregado - " + brand + " " + type);
    }
    
    private void updateDeviceList() {
        deviceListModel.clear();
        List<ISmartDevice> devices = facade.getAllDevices();
        
        for (int i = 0; i < devices.size(); i++) {
            ISmartDevice device = devices.get(i);
            String info = String.format("[%d] %s - %s | Estado: %s",
                i + 1,
                device.getBrand(),
                device.getDeviceType(),
                device.getStatus()
            );
            deviceListModel.addElement(info);
        }
        
        deviceCountLabel.setText("Dispositivos: " + devices.size());
    }
    
    private void controlDevice(boolean turnOn) {
        int selectedIndex = deviceList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this,
                "Por favor seleccione un dispositivo",
                "Advertencia",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        List<ISmartDevice> devices = facade.getAllDevices();
        ISmartDevice device = devices.get(selectedIndex);
        
        if (turnOn) {
            device.turnOn();
            statusLabel.setText("Estado: Dispositivo encendido");
        } else {
            device.turnOff();
            statusLabel.setText("Estado: Dispositivo apagado");
        }
        
        updateDeviceList();
    }
    
    private void removeDevice() {
        int selectedIndex = deviceList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this,
                "Por favor seleccione un dispositivo",
                "Advertencia",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        List<ISmartDevice> devices = facade.getAllDevices();
        ISmartDevice device = devices.get(selectedIndex);
        facade.removeDevice(device);
        
        updateDeviceList();
        statusLabel.setText("Estado: Dispositivo eliminado");
    }
    
    private void clearAllDevices() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Esta seguro de eliminar todos los dispositivos?",
            "Confirmar",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            facade.clearAllDevices();
            updateDeviceList();
            consoleArea.setText("");
            statusLabel.setText("Estado: Sistema limpiado");
        }
    }
    
    private void redirectSystemOut() {
        java.io.OutputStream out = new java.io.OutputStream() {
            @Override
            public void write(int b) {
                updateConsole(String.valueOf((char) b));
            }
            
            @Override
            public void write(byte[] b, int off, int len) {
                updateConsole(new String(b, off, len));
            }
            
            @Override
            public void write(byte[] b) {
                write(b, 0, b.length);
            }
        };
        
        System.setOut(new java.io.PrintStream(out, true));
    }
    
    private void updateConsole(String text) {
        SwingUtilities.invokeLater(() -> {
            consoleArea.append(text);
            consoleArea.setCaretPosition(consoleArea.getDocument().getLength());
        });
    }
}
