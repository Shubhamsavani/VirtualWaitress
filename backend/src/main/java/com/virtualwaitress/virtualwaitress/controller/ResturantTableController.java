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
import com.virtualwaitress.virtualwaitress.entity.ResturantTable;
import com.virtualwaitress.virtualwaitress.service.ResturantTableService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tables")
@CrossOrigin(origins = "http://localhost:5173")
public class ResturantTableController {
	private final ResturantTableService resturantTableService;
	
	//Add Table
	@PostMapping
	public ResturantTable addTable(@RequestBody ResturantTable restTable) {
		return resturantTableService.addTable(restTable);
	}
	
    // Get All Tables
    @GetMapping
    public List<ResturantTable> getAllTables() {

        return resturantTableService.getAllTables();
    }

    // Get Table By ID
    @GetMapping("/{id}")
    public ResturantTable getTableById(@PathVariable Long id) {

        return resturantTableService.getTableById(id);
    }

    // Update Table
    @PutMapping("/{id}")
    public ResturantTable updateTable(@PathVariable Long id,
                                       @RequestBody ResturantTable restaurantTable) {

        return resturantTableService.updateTable(id, restaurantTable);
    }

    // Delete Table
    @DeleteMapping("/{id}")
    public String deleteTable(@PathVariable Long id) {

        resturantTableService.deleteTable(id);

        return "Table Deleted Successfully";
    }
    
    // QR-Based Menu Access
    @GetMapping("/{tableId}/menu")
    public List<MenuItem> getMenuByTable(@PathVariable Long tableId) {

        return resturantTableService.getMenuByTable(tableId);
    }
}
