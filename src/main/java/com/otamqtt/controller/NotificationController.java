package com.otamqtt.controller;

import com.otamqtt.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ota/updates")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    public ResponseEntity<String> updateDevices(@RequestParam String message, @RequestParam String deviceId){
        notificationService.notifyDevice(message, deviceId);
        return ResponseEntity.ok("Message sent successfully to: "+deviceId);
    }
}
