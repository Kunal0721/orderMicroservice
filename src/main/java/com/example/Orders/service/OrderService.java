package com.example.Orders.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.Orders.dto.OrderWithUserResponse;
import com.example.Orders.dto.Users;
import com.example.Orders.entity.Orders;
import com.example.Orders.repository.OrdersRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class OrderService {

	private OrdersRepository repo;
	private WebClient.Builder webClientBuilder;

	public List<Orders> getAllOrders() {
		return repo.findAll();
	}

	public OrderWithUserResponse getOne(Long id) {

		Orders order = repo.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));

		Users user = webClientBuilder.build().get().uri("http://USER-SERVICE/users/" + order.getUserId()).retrieve()
				.bodyToMono(Users.class).block();

		return new OrderWithUserResponse(order.getId(), order.getFoodOrder(), user);
	}

	public Orders saveOrder(Orders order) {
		return repo.save(order);
	}

	public void removeOrder(Long id) {
		repo.deleteById(id);
	}

	public Orders updateOrder(Long id, Orders order) {
		return repo.findById(id).map((a) -> {
			a.setFoodOrder(order.getFoodOrder());
			a.setUserId(order.getUserId());
			return repo.save(a);
		}).orElseThrow(() -> new RuntimeException("Order not found"));
	}
}
