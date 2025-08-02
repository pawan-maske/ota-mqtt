package com.otamqtt.service;

import com.otamqtt.config.MqttConfig;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private MqttConfig mqttConfig;

    public void notifyDevice(String message, String deviceId) {

    }
}
