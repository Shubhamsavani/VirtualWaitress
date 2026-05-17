package com.virtualwaitress.virtualwaitress.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.virtualwaitress.virtualwaitress.entity.MenuItem;
import com.virtualwaitress.virtualwaitress.repository.MenuItemRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MenuItemService {
	private final MenuItemRepository menuItemRepository;
	
	 // Add Menu Item
    public MenuItem addMenuItem(MenuItem menuItem) {
        return menuItemRepository.save(menuItem);
    }

    // Get All Menu Items
    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    // Get Menu Item By ID
    public MenuItem getMenuItemById(Long id) {
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu Item Not Found"));
    }
    
    //Update Menu Item
    public MenuItem updateMenuItem(Long id,MenuItem updatedItem) {
    	MenuItem oldItem = getMenuItemById(id);
    	
    	oldItem.setName(updatedItem.getName());
    	oldItem.setPrice(updatedItem.getPrice());
    	oldItem.setAvailable(updatedItem.isAvailable());
    	oldItem.setCategory(updatedItem.getCategory());
    	oldItem.setDescription(updatedItem.getDescription());
    	
    	return menuItemRepository.save(oldItem);
    }
    
    //Delete Menu Item by Id
    public void deleteMenuItemById(Long id) {
    	menuItemRepository.deleteById(id);
    }
	
}
