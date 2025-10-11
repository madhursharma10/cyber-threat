
#!/bin/bash
# Update packages
sudo yum update -y

# Install Java
sudo amazon-linux-extras install java-openjdk11 -y

# Install Maven
sudo yum install maven -y

# Install Tomcat
sudo yum install wget -y
wget https://downloads.apache.org/tomcat/tomcat-10/v10.1.47/bin/apache-tomcat-10.1.47.tar.gz
tar -xzf apache-tomcat-10.1.47.tar.gz
sudo mv apache-tomcat-10.1.47 /opt/apache-tomcat-10.1.47

# Make scripts executable
sudo chmod +x /opt/apache-tomcat-10.1.47/bin/*.sh

# Start Tomcat
/opt/apache-tomcat-10.1.47/bin/startup.sh
