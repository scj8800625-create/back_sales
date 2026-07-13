package com.example.demo.post.post.entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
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
@Table(name = "comments_reply")
@AllArgsConstructor
@NoArgsConstructor
public class Comments {
	  @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private Long id;
	
	  //private Long F_id;
	  
	  @JoinColumn(name = "p_users_ID", nullable = true)
	  @ManyToOne(fetch = FetchType.LAZY)
      private Users p_users;
	
	  @JoinColumn(name = "c_users_ID")
	  @ManyToOne(fetch = FetchType.LAZY)
      private Users c_users;
	  
	  @JoinColumn(name = "Products_ID")
	  @ManyToOne(fetch = FetchType.LAZY) 
	  private Products products;
	  
	  private String content;
	  
	  private String image_url;
	  
	  private String user_email;
	  @Column(name = "created_at")
	  private LocalDateTime createdat;
	  
	  @ManyToOne(fetch = FetchType.LAZY)
	  @JsonIgnore
	  @JoinColumn(name = "parent_id", nullable = true)
	  private Comments parent;
	  public Comments getParent() {
		    return parent;
		}
	  

	  
	  /*public Comments(
			    Users p_users,
			    Users c_users,
			    Products products,
			    String content,
			    String image_url,
			    String user_email,
			    LocalDateTime created_at,
			    Long F_id
			 
			) {
			    this.p_users = p_users;
			    this.c_users = c_users;
			    this.products = products;
			    this.content = content;
			    this.image_url = image_url;
			    this.user_email = user_email;
			    this.created_at = created_at;
			    this.F_id = F_id;
			}*/
	 /* public Comments(
			    Users p_users,
			    Users c_users,
			    Products products,
			    String content,
			    String image_url,
			    String user_email,
			    LocalDateTime created_at,
			    Long F_id,
			    Comments Parent
			 
			) {
			    this.p_users = p_users;
			    this.c_users = c_users;
			    this.products = products;
			    this.content = content;
			    this.image_url = image_url;
			    this.user_email = user_email;
			    this.created_at = created_at;
			    this.F_id = F_id;
			    this.Parent = Parent;
			}*/
	  public Comments(
			    Users p_users,
			    Users c_users,
			    Products products,
			    String content,
			    String image_url,
			    String user_email,
			    LocalDateTime created_at,
			    Comments parent
			 
			) {
			    this.p_users = p_users;
			    this.c_users = c_users;
			    this.products = products;
			    this.content = content;
			    this.image_url = image_url;
			    this.user_email = user_email;
			    this.createdat = created_at;
			    this.parent = parent;
			}
	  public Comments(
			    Users p_users,
			    Users c_users,
			    Products products,
			    String content,
			    String image_url,
			    String user_email,
			    LocalDateTime created_at
			
			 
			) {
			    this.p_users = p_users;
			    this.c_users = c_users;
			    this.products = products;
			    this.content = content;
			    this.image_url = image_url;
			    this.user_email = user_email;
			    this.createdat = created_at;
			 
			}
}
