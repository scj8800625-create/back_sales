package com.example.demo.member.member.dto;

import lombok.Getter;

@Getter
public class CarUDTO {
    private Long id;
    private Long quantity;
    
    public CarUDTO(Long id, Long quantity) {
        this.id = id;
        this.quantity = quantity;
      
    }
   
    public CarUDTO() {
    }
  

}

