package com.example.demo.post.post.dto;

import lombok.Getter;

@Getter
public class DelPRes {
	String Status;

	public DelPRes(){}
	public DelPRes(String Status) {
		this.Status = Status;
		
	}
}
