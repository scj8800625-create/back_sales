package com.example.demo.member.member.dto;

import lombok.Getter;

@Getter
public class CartDto {
    private String product_number;
    private Long quantity;
    
    public CartDto(String product_number, Long quantity) {
        this.product_number = product_number;
        this.quantity = quantity;
      
    }
   
    public CartDto() {
    }
  

}
