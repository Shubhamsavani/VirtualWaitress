package com.virtualwaitress.virtualwaitress.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.virtualwaitress.virtualwaitress.dto.OrderItemRequest;
import com.virtualwaitress.virtualwaitress.dto.OrderRequest;
import com.virtualwaitress.virtualwaitress.entity.MenuItem;
import com.virtualwaitress.virtualwaitress.entity.OrderItem;
import com.virtualwaitress.virtualwaitress.entity.ResturantOrder;
import com.virtualwaitress.virtualwaitress.entity.ResturantTable;
import com.virtualwaitress.virtualwaitress.repository.MenuItemRepository;
import com.virtualwaitress.virtualwaitress.repository.OrderItemRepository;
import com.virtualwaitress.virtualwaitress.repository.ResturantOrderRepository;
import com.virtualwaitress.virtualwaitress.repository.ResturantTableRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResturantOrderService {
	private final ResturantOrderRepository resturantOrderRepository;
	private final ResturantTableRepository resturantTableRepository;
	private final MenuItemRepository menuItemRepository;
	private final OrderItemRepository orderItemRepository;
	
	public ResturantOrder placeOrder(OrderRequest orderRequest) {
		//Get Table if not return error
		ResturantTable table = resturantTableRepository.findById(orderRequest.getTableId())
			.orElseThrow(() -> new RuntimeException("Table Not found"));
		
		if(table.getStatus().equalsIgnoreCase("OCCUPIED")) {
			throw new RuntimeException("Table already occupied");
		}
		
		table.setStatus("OCCUPIED");
		resturantTableRepository.save(table);
		
		//Creating Restaurant Order
		ResturantOrder order = new ResturantOrder();
		order.setResturantTable(table);
		order.setStatus("PENDING");
		
		//Required because we need to set in order
		List<OrderItem> orderItems = new ArrayList<>();
		double totalAmount = 0;

		for (OrderItemRequest itemRequest : orderRequest.getItems()) {
			MenuItem menuItem = menuItemRepository.findById(itemRequest.getMenuItemId())
				.orElseThrow(() -> new RuntimeException("Menu item not found"));
			
			OrderItem orderItem = new OrderItem();
			orderItem.setMenuItem(menuItem);
			
			orderItem.setQuantity(itemRequest.getQuantity());
			
			//Based on price and quantity of item , getting item Total
			double itemTotal = menuItem.getPrice() * itemRequest.getQuantity();
			
			orderItem.setPrice(itemTotal);
			
			orderItem.setResturantOrder(order);
			
			//Required for final Bill
			totalAmount += itemTotal;
			
			//Adding all orders
			orderItems.add(orderItem);
				
		}
		
		order.setTotalAmount(totalAmount);
		
		order.setOrderItems(orderItems);
		
		ResturantOrder saveOrder = resturantOrderRepository.save(order);
		
		orderItemRepository.saveAll(orderItems);
		
		
		return saveOrder;
	}
	
	  // Get All Orders
    public List<ResturantOrder> getAllOrders() {
        return resturantOrderRepository.findAll();
    }

    // Get Order By ID
    public ResturantOrder getOrderById(Long id) {

        return resturantOrderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order Not Found"));
    }

    // Update Order Status
    public ResturantOrder updateOrderStatus(Long id,
                                             String status) {

        ResturantOrder order = getOrderById(id);

        order.setStatus(status);
        
        if(status.equalsIgnoreCase("DELIVERED")) {
        	ResturantTable table = order.getResturantTable();
        	table.setStatus("AVAILABLE");
        	resturantTableRepository.save(table);
        }

        return resturantOrderRepository.save(order);
    }
}
