package com.example.demo.post.post.dto;

import lombok.Getter;
@Getter
public class ProductNum {
	
	
		String product_number;

		public ProductNum(){}
		public ProductNum(String product_number) {
			this.product_number = product_number;
			
		}
	}