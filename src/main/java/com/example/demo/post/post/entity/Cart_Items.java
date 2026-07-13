package com.example.demo.post.post.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Entity
@Getter
@Table(name = "cart_items")
@AllArgsConstructor
@NoArgsConstructor
public class Cart_Items {

	


	  @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private Long id;
	
	  @JoinColumn(name = "User_ID")
	  @ManyToOne(fetch = FetchType.LAZY)
      private Users users;

      @ManyToOne(fetch = FetchType.LAZY)
	  @JoinColumn(name = "PRODUCT_ID",unique = true)
	  private Products products;
	  
	  private Long quantity;
	  
	  private Long price;
	  
	  private String grade;
	  
	  private String pic_grade;

	  public Cart_Items(Users user, Products products , Long getQuantity, Long price2, String pic_grade) {
		// TODO Auto-generated constructor stub
		  this.users = user;
		  this.products = products;
		  this.quantity=getQuantity;
		  this.price = price2;
		  this.pic_grade=pic_grade;
	}

}
