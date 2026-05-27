package org.example.springAOP.xmlAspect;

import org.example.springAOP.SenderService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) throws Exception {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("xmlConfiguration.xml");
        SenderService senderService = context.getBean(SenderService.class,App.class);
        senderService.send("New MESSAGE!");
        senderService.serviceException();
    }
}
