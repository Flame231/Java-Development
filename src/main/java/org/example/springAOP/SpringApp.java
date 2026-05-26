package org.example.springAOP;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SpringApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(SpringConfiguration.class);
        SenderService senderService = context.getBean(SenderService.class);
        senderService.send("Новое сообщение!");
    }
}
