package com.virtualwaitress.virtualwaitress.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.virtualwaitress.virtualwaitress.dto.OrderRequest;
import com.virtualwaitress.virtualwaitress.entity.ResturantOrder;
import com.virtualwaitress.virtualwaitress.service.ResturantOrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {

	private final ResturantOrderService orderService;
	
	@PostMapping
	public ResturantOrder placeOrder(@RequestBody OrderRequest orderRequest) {
		return orderService.placeOrder(orderRequest);
	}
	
	@GetMapping
	public List<ResturantOrder> getAllOrders(){
		return orderService.getAllOrders();
	}
	
	@GetMapping("/{id}")
	public ResturantOrder getOrderById(@PathVariable Long id) {
		return orderService.getOrderById(id);
	}
	
	@PutMapping("/{id}/status")
	public ResturantOrder getOrderById(@PathVariable Long id,@RequestParam String status) {
		return orderService.updateOrderStatus(id,status);
	}
	
	
}
