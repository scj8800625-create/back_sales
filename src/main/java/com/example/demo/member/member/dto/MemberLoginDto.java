package com.example.demo.member.member.dto;

import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class MemberLoginDto {
	@Size(min = 2, max=20, message = "email이 잘못되었습니다.")
	private String email;
	@Size(min = 2, max=20, message = "Password가 잘못되었습니다.")
	private String password;
	public MemberLoginDto(String email, String password){
		this.email=email;
		this.password=password;
	}
	public String getEmail() {
		return this.email;
	}
	public String getPassword() {
		return this.password;
	}
	
	 public MemberLoginDto() {}
}
