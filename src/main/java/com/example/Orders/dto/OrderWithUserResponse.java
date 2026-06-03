package com.example.Orders.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderWithUserResponse {
	private Long id;
	private String foodOrder;
	private Users user;
}
