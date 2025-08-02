package com.otamqtt.config;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Consists of all the configuration required for MQTT
 */
@Configuration
public class MqttConfig {

    @Value("${mqtt.broker.url}")
    private String brokerUrl;

    @Value("${mqtt.clientId}")
    private String clientId;

    /**
     *
     * @return MqttClient bean
     * @throws Exception
     */
    @Bean
    public MqttClient mqttClient(){
        try (MqttClient mqttClient = new MqttClient(brokerUrl, clientId);) {
            MqttConnectOptions options = new MqttConnectOptions();
            options.setCleanSession(true);
            mqttClient.connect(options);
            return mqttClient;
        } catch (MqttException e) {
            throw new RuntimeException(e);
        }

    }
}
