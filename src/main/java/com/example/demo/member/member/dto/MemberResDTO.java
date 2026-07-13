package com.example.demo.member.member.dto;

import lombok.Getter;

@Getter
public class MemberResDTO {
	private String status;
	private Long id;
	private String email;
	
	public MemberResDTO(String status, Long id) {
		this.id = id;
		this.status = status;
	}
	
	public MemberResDTO(String status, Long id, String email) {
		this.email = email;
		this.status = status;
		this.id=id;
	}
	public MemberResDTO() {
		
	}

}
