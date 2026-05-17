package com.virtualwaitress.virtualwaitress.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.virtualwaitress.virtualwaitress.entity.MenuItem;
import com.virtualwaitress.virtualwaitress.service.MenuItemService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/menu")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class MenuItemController {
   private final MenuItemService menuItemService;
   
   @PostMapping
   public MenuItem addMenuItem(@RequestBody MenuItem menuItem) {
	   return menuItemService.addMenuItem(menuItem);
   }
   
   @GetMapping
   public List<MenuItem> getAllMenuItem(){
	   return menuItemService.getAllMenuItems();
   }
   
   @GetMapping("/{id}")
   public MenuItem getMenuItemById(@PathVariable Long id) {
	   return menuItemService.getMenuItemById(id);
   }
   
   @PutMapping("/{id}")
   public MenuItem updateMenuItemById(@PathVariable Long id,@RequestBody MenuItem menuItem) {
	   return menuItemService.updateMenuItem(id, menuItem);
   }
   
   @DeleteMapping("/{id}")
   public String deleteMenuItem(@PathVariable Long id) {
	   menuItemService.deleteMenuItemById(id);
	   return "Menu Item Deleted Successfully";
   }
}
