package com.virtualwaitress.virtualwaitress.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.virtualwaitress.virtualwaitress.entity.MenuItem;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long>{
	List<MenuItem> findByAvailableTrue();
}
