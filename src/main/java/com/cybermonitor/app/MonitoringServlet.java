package com.cybermonitor.app;

import com.cybermonitor.monitoring.NetworkMonitor;
import com.cybermonitor.monitoring.FileMonitor;
import com.cybermonitor.monitoring.LoginMonitor;
import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class MonitoringServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        response.getWriter().println("<h2>Monitoring Started Successfully!</h2>");
        response.getWriter().println("<p>The Cyber Threat Monitoring System is now active.</p>");

        // Initialize and start monitors
        NetworkMonitor networkMonitor = new NetworkMonitor();
        FileMonitor fileMonitor = new FileMonitor("/home/ubuntu/cyber-threat-monitoring-system/monitored");
        LoginMonitor loginMonitor = new LoginMonitor();

        networkMonitor.startMonitoring();
        fileMonitor.startMonitoring();
        loginMonitor.startMonitoring();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}

