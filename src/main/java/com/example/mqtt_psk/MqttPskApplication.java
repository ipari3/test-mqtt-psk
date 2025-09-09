package com.example.mqtt_psk;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MqttPskApplication {

	public static void main(String[] args) {
		SpringApplication.run(MqttPskApplication.class, args);

		try {
			String brokerUrl = "ssl://localhost:8883";
			String clientId = "YourClientID";
			String topic = "test/topic";
			String payload = "hello mqtt";
			String identity = "identity1";
			String psk = "ABCD1234EF5678";  // Sample PSK

			MqttClient client = new MqttClient(brokerUrl, clientId);
			MqttConnectOptions options = new MqttConnectOptions();

			// Set the custom SSLSocketFactory
			options.setSocketFactory(CustomPSKSSLSocketFactory.getSocketFactory(identity, psk));

			client.connect(options);
			System.out.println("Connected to broker with PSK");

			// Publish a message
			MqttMessage message = new MqttMessage(payload.getBytes());
			message.setQos(1);
			client.publish(topic, message);
			System.out.println("Message published");

			// Subscribe to the topic
			client.subscribe(topic, (t, msg) -> {
				System.out.println("Received message: " + new String(msg.getPayload()));
			});

			// Keep the client connected to receive messages
			Thread.sleep(5000);

			client.disconnect();
			System.out.println("Disconnected from broker");
		} catch (Exception e) {
			e.printStackTrace();
		}



	}

}
