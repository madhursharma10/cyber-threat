
package com.cybermonitor.alerts;

import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;
import com.cybermonitor.utils.Logger;

public class SNSAlert {
    private SnsClient snsClient = SnsClient.create();

    public void sendAlert(String message, String topicArn) {
        Logger.log("SNSAlert: Sending SNS alert -> " + message);
        PublishRequest request = PublishRequest.builder()
                .message(message)
                .topicArn(topicArn)
                .build();
        snsClient.publish(request);
    }
}
