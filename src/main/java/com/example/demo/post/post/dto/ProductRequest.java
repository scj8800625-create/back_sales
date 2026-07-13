package com.example.demo.post.post.dto;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.Getter;

@Getter
public class ProductRequest {
    private Long id;
    private String product_number;
    private String name;
    private String size;
    private Long price;
    private String color;
    private String imageUrl;
    private Integer stock;
    private String description;
    private String pic_grade;
    private LocalDateTime created_at;
    
   public ProductRequest() {}
    public ProductRequest(  Long id,
           String product_number,
            String name,
            String size,
            Long price,
            String color,
            String imageUrl,
            Integer stock,
            String description,
            String pic_grade
            ) {
        this.id = id;
        this.product_number = product_number;
        this.name = name;
        this.size = size;
        this.price = price;
        this.color = color;
        this.imageUrl = imageUrl;
        this.stock = stock;
        this.description = description;
        this.pic_grade = pic_grade;
        this.created_at = LocalDateTime.now();
    }
}
