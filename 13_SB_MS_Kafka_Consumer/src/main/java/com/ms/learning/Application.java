package com.ms.learning;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.KafkaListener;

import com.ms.learning.constant.AppConstant;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
	
	@KafkaListener(topics = AppConstant.ORDER_TOPIC , groupId = "new_orders") 
	public void getMsg(String order) {
		System.out.println(" ** Message Received from Kafka Topic ** ");
		System.out.println(order);
		
		// logic to process the msg further
	}

}
