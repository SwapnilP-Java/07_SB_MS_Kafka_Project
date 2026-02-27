package com.ms.learning.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import com.ms.learning.binding.Order;
import com.ms.learning.constant.AppConstant;

@Service
public class OrderService {

	@Autowired
	private KafkaTemplate<String , Object> kafkaTemplate;
	
	public String createOrder(Order order) {
		kafkaTemplate.send(AppConstant.ORDER_TOPIC, order);
		return "Order is created in Kafka Topic";
	}
	
}
