package com.virtualwaitress.virtualwaitress.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.virtualwaitress.virtualwaitress.entity.MenuItem;
import com.virtualwaitress.virtualwaitress.entity.ResturantTable;
import com.virtualwaitress.virtualwaitress.repository.MenuItemRepository;
import com.virtualwaitress.virtualwaitress.repository.ResturantTableRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResturantTableService {
	private final ResturantTableRepository resturantTableRepository;
	private final MenuItemRepository menuItemRepository;
	
	// Add Table
    public ResturantTable addTable(ResturantTable restaurantTable) {
        return resturantTableRepository.save(restaurantTable);
    }

    // Get All Tables
    public List<ResturantTable> getAllTables() {
        return resturantTableRepository.findAll();
    }

    // Get Table By ID
    public ResturantTable getTableById(Long id) {

        return resturantTableRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Table Not Found"));
    }

    // Update Table
    public ResturantTable updateTable(Long id,
                                       ResturantTable updatedTable) {

        ResturantTable existingTable = getTableById(id);

        existingTable.setTableNumber(updatedTable.getTableNumber());
        existingTable.setQrCodeUrl(updatedTable.getQrCodeUrl());
        existingTable.setStatus(updatedTable.getStatus());

        return resturantTableRepository.save(existingTable);
    }
    
    // Delete Table
    public void deleteTable(Long id) {
        resturantTableRepository.deleteById(id);
    }
    
    //Get Menu by table Id( QR Routing)
    public List<MenuItem> getMenuByTable(Long tableId) {

    	//Check if table exists or not
        resturantTableRepository.findById(tableId)
                .orElseThrow(() -> new RuntimeException("Table Not Found"));

        return menuItemRepository.findByAvailableTrue();
    }
}
