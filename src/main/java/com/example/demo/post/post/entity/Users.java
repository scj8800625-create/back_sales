package com.example.demo.post.post.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Setter
@Entity
@Getter
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
public class Users {
	

	 @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;
	 
	 @Column(unique = true, nullable = false)
	 private String email;
	 
	 private String password;
	 
	 public Users(String email, String password) {
		 this.email = email;
		 this.password=password; 
	 }
	 public String getEmail() {
		 return this.email;
	 }
	 public Long getId() {
		// TODO Auto-generated method stub
		return this.id;
	 }
}
