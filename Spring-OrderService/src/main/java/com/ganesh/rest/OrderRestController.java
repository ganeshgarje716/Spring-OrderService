package com.ganesh.rest;

import java.util.LinkedHashMap;
import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class OrderRestController {
	
	
//	@Autowired
//	RestTemplate restTemplate;
	
	
	
	@GetMapping("/order/{id}")
	public ResponseEntity<Map<String, Object>> getOrderById(@PathVariable Integer id) {
		
		Map<String, Object> order = new LinkedHashMap<>();
		
//		Map customer = restTemplate.getForObject("http://localhost:8080/customer/101", Map.class);
		
		order.put("Id", id);
		order.put("Name", "Laptop");
		order.put("Price", 45000.00);
		order.put("Qty", 6);
		order.put("DeliveryAddress", "Garje Homes, Samtaji Ngar, Jamkhed");
//		order.put("Customer", customer);
		
		return new ResponseEntity<Map<String, Object>>(order, HttpStatus.OK);
	}

}
