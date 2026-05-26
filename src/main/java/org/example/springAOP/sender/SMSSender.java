package org.example.springAOP.sender;

import org.example.springAOP.qualifiers.SMSQualifier;
import org.springframework.stereotype.Component;

@Component
@SMSQualifier
public class SMSSender implements Sender {
    @Override
    public void send(String message) {
        System.out.println("Send by sms: " + message);
    }
}
