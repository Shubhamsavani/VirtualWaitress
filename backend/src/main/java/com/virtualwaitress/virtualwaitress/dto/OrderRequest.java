package com.virtualwaitress.virtualwaitress.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {
	private Long tableId;
	private List<OrderItemRequest> items;
}
