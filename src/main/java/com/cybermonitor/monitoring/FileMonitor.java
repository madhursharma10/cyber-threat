package com.cybermonitor.monitoring;

import com.cybermonitor.utils.AppLogger;
import com.cybermonitor.alerts.SNSAlert; // ✅ Added import for SNS alerts
import java.io.IOException;
import java.nio.file.*;

public class FileMonitor implements Runnable {
    private final Path folderPath;

    public FileMonitor(String folderPath) {
        this.folderPath = Paths.get(folderPath);
    }

    // Start the monitoring thread
    public void startMonitoring() {
        Thread t = new Thread(this, "FileMonitorThread");
        t.start();
    }

    @Override
    public void run() {
        AppLogger.log("FileMonitor: Monitoring suspicious files...");

        try {
            WatchService watchService = FileSystems.getDefault().newWatchService();
            folderPath.register(
                watchService,
                StandardWatchEventKinds.ENTRY_CREATE,
                StandardWatchEventKinds.ENTRY_MODIFY,
                StandardWatchEventKinds.ENTRY_DELETE
            );

            while (true) {
                WatchKey key = watchService.take(); // wait for file events

                for (WatchEvent<?> event : key.pollEvents()) {
                    String fileName = event.context().toString();
                    WatchEvent.Kind<?> kind = event.kind();

                    String alertMessage = "FileMonitor detected " + kind.name() + " on file: " + fileName;
                    AppLogger.log("FileMonitor: " + alertMessage);

                    // ✅ Send SNS alert
                    try {
                        SNSAlert.sendAlert(alertMessage);
                    } catch (Exception e) {
                        AppLogger.log("FileMonitor: Failed to send SNS alert - " + e.getMessage());
                    }
                }

                boolean valid = key.reset();
                if (!valid) {
                    AppLogger.log("FileMonitor: WatchKey no longer valid. Stopping monitor.");
                    break;
                }
            }

        } catch (IOException | InterruptedException e) {
            AppLogger.log("FileMonitor: Error monitoring files - " + e.getMessage());
        }
    }
}

