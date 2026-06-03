package com.example.Orders.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Orders.dto.OrderWithUserResponse;
import com.example.Orders.entity.Orders;
import com.example.Orders.service.OrderService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/orders")
@AllArgsConstructor
public class OrderController {

	private OrderService service;

	@GetMapping
	public List<Orders> getAllOrders() {
		return service.getAllOrders();
	}

	@GetMapping("/{id}")
	public OrderWithUserResponse getOne(@PathVariable Long id) {
		return service.getOne(id);
	}

	@PostMapping
	public Orders saveOrders(@RequestBody Orders order) {
		return service.saveOrder(order);
	}

	@PutMapping("/{id}")
	public Orders updateOrders(@PathVariable Long id, @RequestBody Orders order) {
		return service.updateOrder(id, order);
	}

	@DeleteMapping("/{id}")
	public String deleteOrders(@PathVariable Long id) {
		service.removeOrder(id);
		return "order deleted successfully..";
	}
}
