package com.virtualwaitress.virtualwaitress.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResturantOrder {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String status;
	private double totalAmount;
	
	@CreationTimestamp
	@Column(name="created_at",updatable=false)
	private LocalDateTime createdAt;
	
	@ManyToOne
	@JoinColumn(name="table_id")
	private ResturantTable resturantTable;
	
	@OneToMany(mappedBy = "resturantOrder",
	        cascade = CascadeType.ALL)
	private List<OrderItem> orderItems;
}
