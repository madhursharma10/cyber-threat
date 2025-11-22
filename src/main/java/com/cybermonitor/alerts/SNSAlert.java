package com.cybermonitor.alerts;

import com.cybermonitor.utils.AppLogger;
import java.io.InputStream;
import java.util.Properties;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;
import software.amazon.awssdk.services.sns.model.PublishResponse;
import software.amazon.awssdk.regions.Region;

public class SNSAlert {

    private static String topicArn;

    static {
        try (InputStream input = SNSAlert.class.getClassLoader().getResourceAsStream("config.properties")) {
            Properties props = new Properties();
            props.load(input);
            topicArn = props.getProperty("sns.topicArn");
        } catch (Exception e) {
            AppLogger.log("SNSAlert: Failed to load SNS topic ARN - " + e.getMessage());
        }
    }

    public static void sendAlert(String message) {
        try {
            Region region = Region.AP_SOUTH_1;
            SnsClient snsClient = SnsClient.builder().region(region).build();

            PublishRequest request = PublishRequest.builder()
                    .topicArn(topicArn)
                    .message("🚨 Cyber Threat Alert Detected 🚨\n\n" + message)
                    .subject("Cyber Threat Monitoring Alert")
                    .build();

            PublishResponse result = snsClient.publish(request);
            AppLogger.log("SNSAlert: Alert sent successfully (MessageId: " + result.messageId() + ")");
        } catch (Exception e) {
            AppLogger.log("SNSAlert: Failed to send alert - " + e.getMessage());
        }
    }
}

