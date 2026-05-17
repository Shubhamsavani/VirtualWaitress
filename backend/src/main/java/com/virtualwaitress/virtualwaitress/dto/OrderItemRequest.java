package com.virtualwaitress.virtualwaitress.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemRequest {
	private Long menuItemId;
	private int quantity;
}
