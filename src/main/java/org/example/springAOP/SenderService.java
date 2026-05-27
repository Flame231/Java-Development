package org.example.springAOP;

import lombok.Setter;
import org.example.springAOP.sender.Sender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Setter
@Service
public class SenderService {

    @Autowired
    @Qualifier(value = "sms")
    private Sender sender;

    public void send(String message) {
        sender.send(message);
    }

    public void exception() throws Exception {
        throw new Exception();
    }
}
