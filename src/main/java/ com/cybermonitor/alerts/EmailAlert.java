
package com.cybermonitor.alerts;

import com.cybermonitor.utils.Logger;

public class EmailAlert {
    public void sendAlert(String message) {
        Logger.log("EmailAlert: Sending email alert -> " + message);
        // Integrate JavaMail API here
    }
}
