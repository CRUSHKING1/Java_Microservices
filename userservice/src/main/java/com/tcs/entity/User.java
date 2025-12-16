package com.tcs.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="user30")
public class User {
   
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private long id;
	private String userName;
	private String email;
	private String contactNo;
	
	public User(String userName, String email, String contactNo) {
		super();
		this.userName = userName;
		this.email = email;
		this.contactNo = contactNo;
	}
		
}
