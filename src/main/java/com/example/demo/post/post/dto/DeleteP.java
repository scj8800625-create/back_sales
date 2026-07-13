package com.example.demo.post.post.dto;

import lombok.Getter;

@Getter
public class DeleteP {
	String product_number;
	
	public DeleteP() {
		
	}
	public DeleteP(String product_number) {
		this.product_number = product_number;
	}
	
}
