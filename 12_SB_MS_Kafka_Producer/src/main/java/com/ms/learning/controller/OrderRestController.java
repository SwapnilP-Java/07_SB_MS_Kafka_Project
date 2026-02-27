package com.ms.learning.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ms.learning.binding.Order;
import com.ms.learning.service.OrderService;

@RestController
public class OrderRestController {

	@Autowired
	private OrderService orderService;
	
	@PostMapping("/order")
	public ResponseEntity<?> placeOrder(@RequestBody Order order) {
		String order2 = orderService.createOrder(order);
		return new ResponseEntity<>(order2 , HttpStatus.CREATED);
	}
	
}
