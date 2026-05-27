package org.example.springAOP.sender;

import org.example.springAOP.qualifiers.EmailQualifier;
import org.springframework.stereotype.Component;

@Component
@EmailQualifier
public class EmailSender implements Sender {
    @Override
    public void send(String message) {
        System.out.println("Send by email: " + message);
    }
}
