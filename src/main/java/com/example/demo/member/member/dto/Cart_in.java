package com.example.demo.member.member.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
public class Cart_in {
	   String status;
	   Long id;
       String product_number;
       String name;
       String size;
       Long price;
       String color;
       String imageUrl;
       Integer stock;
       String description;
       LocalDateTime created_at;
       String pic_grade;
       public Cart_in() {
       
       }
       public Cart_in(String status) {
           this.status = status;
       }
	   public Cart_in(
		       Long id,
		       String Product_number,
		       String Name,
		       String Size,
		       Long Price,
		       String Color,
		       String imageUrl,
		       Integer stock,
		       String Description,
		       LocalDateTime now,
		       String Grade) {
		   this.id=id;
		   this.product_number=Product_number;
	       this.name=Name ;
	       this.size= Size;
	       this.price = Price;
	       this.color=Color;
	       this.imageUrl = imageUrl;
	       this.stock=stock;
	       this.description=Grade;
	       this.created_at=now;
	       this.pic_grade=Grade;
	   }
       
}
