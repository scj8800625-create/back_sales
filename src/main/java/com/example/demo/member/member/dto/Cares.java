package com.example.demo.member.member.dto;

import java.util.List;

import lombok.Getter;

@Getter
public class Cares {
	
	String status;
	public List<CartDtoRes> CDR;
	public Cares(List<CartDtoRes> CDR) {
		this.CDR=CDR;
	}
	public Cares(String status) {
		this.status=status;
	}
	public Cares() {
		
	}
}
