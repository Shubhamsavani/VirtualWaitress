package com.virtualwaitress.virtualwaitress.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.virtualwaitress.virtualwaitress.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long>{

}
