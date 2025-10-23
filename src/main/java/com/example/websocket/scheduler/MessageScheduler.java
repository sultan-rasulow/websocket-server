package com.example.websocket.scheduler;

import com.example.websocket.handler.MessageWebSocketHandler;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class MessageScheduler {

    private final MessageWebSocketHandler webSocketHandler;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public MessageScheduler(MessageWebSocketHandler webSocketHandler) {
        this.webSocketHandler = webSocketHandler;
    }

    @Scheduled(fixedRate = 5000)
    public void sendPeriodicMessage() {
        String message = "Server message: " + LocalDateTime.now().format(formatter);
        System.out.println("Sending message: " + message);
        webSocketHandler.sendMessageToAll(message);
    }
}
