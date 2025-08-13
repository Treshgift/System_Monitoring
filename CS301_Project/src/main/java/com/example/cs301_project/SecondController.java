package com.example.cs301_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;
import java.util.Random;

public class SecondController {

    @FXML
    private Button refreshBtn;

    @FXML
    private Button exitBtn;

    @FXML
    private Label CPU_label;

    @FXML
    private Label Memory_Field_Value;

    @FXML
    private Label Temp_Label;

    @FXML
    private ProgressBar CPU_Bar;

    @FXML
    private ProgressBar Memory_Bar;

    @FXML
    private ProgressBar Temp_Bar;

    @FXML
    private void handleRefreshButton(ActionEvent event) {
        updateCPUUsage();
        updateMemoryUsage();
        updateTemperature();
    }

    @FXML
    private void handleExitButton(ActionEvent event) {
        System.exit(0);
    }

    // --- CPU USAGE ---
    private void updateCPUUsage() {
        OperatingSystemMXBean osBean = ManagementFactory.getPlatformMXBean(OperatingSystemMXBean.class);
        double cpuLoad = osBean.getCpuLoad(); // 0.0 to 1.0
        if (cpuLoad < 0) cpuLoad = 0; // Sometimes -1 if not available
        CPU_label.setText(String.format("%.1f%%", cpuLoad * 100));
        CPU_Bar.setProgress(cpuLoad);
    }

    // --- MEMORY USAGE ---
    private void updateMemoryUsage() {
        OperatingSystemMXBean osBean = ManagementFactory.getPlatformMXBean(OperatingSystemMXBean.class);
        long totalMemory = osBean.getTotalMemorySize();
        long freeMemory = osBean.getFreeMemorySize();
        double usedMemoryPercent = (double)(totalMemory - freeMemory) / totalMemory;
        Memory_Field_Value.setText(String.format("%.1f%%", usedMemoryPercent * 100));
        Memory_Bar.setProgress(usedMemoryPercent);
    }

    // --- TEMPERATURE ---
    private void updateTemperature() {

        Random random = new Random();
        double temp = 40 + (random.nextDouble() * 40);
        Temp_Label.setText(String.format("%.1f°C", temp));
        Temp_Bar.setProgress(temp / 100.0);
    }

    @FXML

    //TODO :refresh the data when the scene is initialized
    private void initialize() {
        handleRefreshButton(null);
    }
}
