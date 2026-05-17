package com.virtualwaitress.virtualwaitress.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="resturant_tables")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResturantTable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String tableNumber;
	private String qrCodeUrl;
	private String status;
}
