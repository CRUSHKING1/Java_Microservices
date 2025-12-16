package com.tcs.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Laptop {
    
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private Integer assetId;
	private String companyName;
	private LocalDate manufactureDate;
	private String performance;
	private Boolean assigned;
}
