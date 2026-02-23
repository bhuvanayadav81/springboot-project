package com.vcube.sbapp05.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="user2")
@Data
public class User {
	@Id 
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int uid;
	String username;
	String password;
	String email;
	private Long phone;
	

}
