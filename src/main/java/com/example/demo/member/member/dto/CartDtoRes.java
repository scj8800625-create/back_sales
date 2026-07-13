package com.example.demo.member.member.dto;

import java.util.List;

import com.example.demo.post.post.entity.Cart_Items;
import com.example.demo.post.post.entity.Products;
import com.example.demo.post.post.entity.Users;

import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
public class CartDtoRes {
	private String status;
	private String name;
	private Long id;
	private Long user_id; 
	private String product_number;
	private Long quantity;
	private Long price;
	private String pic_grade;
	  
	public CartDtoRes(String status) {
	  this.status=status;
	}
	
	public CartDtoRes(String name, Long id,
	Long user_id,
	 String product_number,
	 Long quantity,
	 Long price, String pic_grade) {
		this.name=name;
		this.id = id;
		this.user_id=user_id; 
		this.product_number=product_number;
		this.quantity=quantity;
		this.price=price;
		this.pic_grade=pic_grade;
		
	}
	 public CartDtoRes() {}
	 
}
