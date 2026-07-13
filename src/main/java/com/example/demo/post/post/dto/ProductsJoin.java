package com.example.demo.post.post.dto;

import lombok.Getter;

@Getter
public class ProductsJoin {
    String name;
    public String getName() {
    	return this.name;
    }
    String product_number;
    public String getProduct_number() {
    	return this.product_number;
    }
    String color;
    public String getColor() {
    	return this.color;
    }
    String size;
    public String getSize() {
    	return this.size;
    }
    Long id;
    public Long getId() {
    	return this.id;
    }
    String minPrice;
    public String getMinPrice() {
    	return this.minPrice;
    }
    String maxPrice;
    public String getMaxPrice() {
    	return this.maxPrice;
    }
    public ProductsJoin() {
    	
    }
}
