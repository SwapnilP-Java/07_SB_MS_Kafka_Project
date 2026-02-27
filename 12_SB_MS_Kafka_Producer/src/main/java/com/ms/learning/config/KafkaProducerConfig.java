package com.ms.learning.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;
import com.ms.learning.constant.AppConstant;

// This class will represent the connections details to connect with the kafka server
@Configuration
public class KafkaProducerConfig {
	
	// Using kafka template we can publish the msg to the topic  
	@Bean
	public KafkaTemplate<String , Object> kafkaTemplate() {
		return new KafkaTemplate<>(producerFactory());
	}
	
	@Bean
	public ProducerFactory<String , Object> producerFactory() {
		
		Map<String , Object> configProps = new HashMap<>();
		
		// It will represent the URL of Kafka Server on which port kafka is running 
		configProps.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG , AppConstant.HOST);
		
		// This is the key & key is in the STring format (Key is our topic name)
		configProps.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG , StringSerializer.class);
		
		// This is the value & value is in the JSON format (Value is Data(order))
		configProps.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG , JsonSerializer.class);
		
		return new DefaultKafkaProducerFactory<String , Object>(configProps);
		
	}
	// By using single ProducerConfig class we can publish multiple msg to multiple kafka topic 
}
