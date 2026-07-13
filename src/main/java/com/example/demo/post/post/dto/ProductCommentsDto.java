package com.example.demo.post.post.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.demo.post.post.entity.Comments;
import com.example.demo.post.post.entity.Products;
import com.example.demo.post.post.entity.Users;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class ProductCommentsDto {
	   private Long id;
       private String content;
       private String user_email;
       private Long user_id;
       private String image_url;
       private Long parent_id;
       private LocalDateTime created_at;
       private Long reply_id;
       private ProductCommentsDto replies;
       
      public void setRelies(ProductCommentsDto replies) {
    	   this.replies=replies;
       }
       
       
       
     public ProductCommentsDto() {
    	 
     }
     
  
     
     public ProductCommentsDto(	   
    		    Long id,
    	        String content,
    	        String user_email,
    	       Long user_id,
    	        String image_url,
    	       LocalDateTime created_at,
    	        Long reply_id,
    	        ProductCommentsDto replies){
    	 this.id=id;
    	 this.content=content;
    	 this.user_email=user_email;
    	 this.user_id=user_id;
    	 this.image_url=image_url;
    	 this.created_at=created_at;
    	 this.reply_id=reply_id;
    	 this.replies=replies;
			   }



	 public ProductCommentsDto(Long id, String content, String user_email, Long user_id, String image_url, 
			LocalDateTime created_at, Long reply_id) {
	 	 this.id=id;
	  	 this.content=content;
	  	 this.user_email=user_email;
	  	 this.user_id=user_id;
	  	 this.image_url=image_url;
	  	 this.created_at=created_at;
	  	 this.reply_id=reply_id;
	  
	 }
     
   

}
