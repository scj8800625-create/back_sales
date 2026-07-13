package com.example.demo.post.post.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class Products {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    public Long getId() {
    	return this.id;
    }
   
    @Column(unique = true)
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
    private String grade;
    public String getGrade() {
    	return this.grade;
    }
    
    private String pic_grade;
    public String getpic_Grade() {
    	return this.pic_grade;
    }
    
    public Products(String productNumber, String name, String size, Long price, String color, 
    		String image_url, Integer stock, String description, String grade, String pic_grade) {
    	this.productNumber=productNumber;
    	this.name=name;
    	this.size=size;
    	this.price=price;
    	this.color=color;
		this.image_url=image_url;
		this.stock=stock;
		this.description=description;
		this.grade = grade;
		this.created_at=LocalDateTime.now();
		this.pic_grade = pic_grade;
    }
}
