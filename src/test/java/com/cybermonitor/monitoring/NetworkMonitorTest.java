package com.cybermonitor.monitoring;

import org.junit.Test;
import com.cybermonitor.utils.AppLogger;

public class NetworkMonitorTest {

    @Test
    public void testMonitoring() {
        NetworkMonitor monitor = new NetworkMonitor();
        monitor.startMonitoring();
        AppLogger.log("NetworkMonitorTest: Network monitoring test executed successfully.");
    }
}

