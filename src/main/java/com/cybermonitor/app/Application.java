package com.cybermonitor.app;

import com.cybermonitor.monitoring.NetworkMonitor;
import com.cybermonitor.monitoring.FileMonitor;
import com.cybermonitor.monitoring.LoginMonitor;

public class Application {
    public static void main(String[] args) {
        System.out.println("Cyber Threat Monitoring System Starting...");

        // Initialize monitors
        NetworkMonitor networkMonitor = new NetworkMonitor();
        FileMonitor fileMonitor = new FileMonitor("/home/ubuntu/cyber-threat-monitoring-system/monitored");
        LoginMonitor loginMonitor = new LoginMonitor();

        // Start monitoring
        networkMonitor.startMonitoring();
        fileMonitor.startMonitoring();
        loginMonitor.startMonitoring();

        System.out.println("Monitoring started successfully.");
    }
}

