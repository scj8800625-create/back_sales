package com.example.demo.post.post.dto;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import lombok.Getter;

@Getter
public class PISTATUS {
	   private Long id;
	    
		public Long getId() {
	    	return this.id;
	    }
	   
	    private String productNumber;
	    public String getProduct_number() {
	    	return this.productNumber;
	    }
	    private String name;
	    public String getName() {
	    	return this.name;
	    }
	    private String size;
	    public String getSize() {
	    	return this.size;
	    }
	    private Long price;
	    public Long getPrice() {
	    	return this.price;
	    }
	    private String color;
	    public String getColor() {
	    	return this.color;
	    }
	    private String image_url;
	    public String getImage_url() {
	    	return this.image_url;
	    }
	    private Integer stock;
	    public Integer getStock() {
	    	return this.stock;
	    }
	    private String description;
	    public String getDescription() {
	    	return this.description;
	    }
	    private LocalDateTime created_at;
	    public LocalDateTime getCreated_at() {
	    	return this.created_at;
	    }
	    private String pic_grade;
	    public String getpic_grade() {
	    	return this.pic_grade;
	    }
	    private String Status;
	    public String getStatus() {
	    	return this.Status;
	    }
	public PISTATUS(String productNumber, String name, String size, Long price, String color, 
    		String image_url, Integer stock, String description, String pic_grade, LocalDateTime created_at, String Status) {
    	this.productNumber=productNumber;
    	this.name=name;
    	this.size=size;
    	this.price=price;
    	this.color=color;
		this.image_url=image_url;
		this.stock=stock;
		this.description=description;
		this.pic_grade = pic_grade;
		this.created_at= created_at;
		this.Status = Status;
    }
	public PISTATUS(String productNumber, String Status) {
		this.Status = Status;
		this.productNumber=productNumber;
	}
	public PISTATUS() {
	
	}
}
