package com.example.demo.post.post.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Comments_insert {
	private Long product_id;
	private String content;
	private String image_url;
	private Long parent_id;
	private Long reply_id;
	public Comments_insert() {
		
	}
}
