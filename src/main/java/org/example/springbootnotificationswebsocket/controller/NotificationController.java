package org.example.springbootnotificationswebsocket.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class NotificationController {

    //publishing messages to stomp queue
    @MessageMapping("/sendNotification")
    @SendTo("/topic/notification")
    public String sendNotification(String message) {
        return message;
    }
}
