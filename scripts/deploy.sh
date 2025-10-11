
#!/bin/bash
# Build project
mvn clean package

# Copy WAR to Tomcat
sudo cp target/cyber-threat-monitor.war /opt/apache-tomcat-10.1.47/webapps/

# Restart Tomcat
/opt/apache-tomcat-10.1.47/bin/shutdown.sh
/opt/apache-tomcat-10.1.47/bin/startup.sh

echo "Deployment complete!"
