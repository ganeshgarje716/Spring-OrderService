package com.ganesh.rest;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderRestController {
	
	
	
	@GetMapping("/order/{id}")
	public ResponseEntity<Map<String, Object>> getOrderById(@PathVariable Integer id) {
		
		Map<String, Object> order = new LinkedHashMap<>();
		
		order.put("Id", id);
		order.put("Name", "Laptop");
		order.put("Price", 45000.00);
		order.put("Qty", 6);
		order.put("DeliveryAddress", "Garje Homes, Samtaji Ngar, Jamkhed");
		
		return new ResponseEntity<Map<String, Object>>(order, HttpStatus.OK);
	}

}
