package com.example.demo.post.post.dto;

import lombok.Getter;

@Getter
public class ProductInsert {
    String name;
    String product_number;
    String size;
    Long price;
    String color;
    String description;
    String image_url;
    String pic_grade;
    Integer stock;
    public ProductInsert() {
    
    }
}
