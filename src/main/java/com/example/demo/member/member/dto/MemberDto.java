package com.example.demo.member.member.dto;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Data
@Getter
public class MemberDto {

	@Size(min = 2, max=20, message = "email이 잘못되었습니다.")
	private String email;
	@Size(min = 2, max=20, message = "Password가 잘못되었습니다.")
	private String password;
	@Size(min = 2, max=20, message = "Grade가 잘못되었습니다.")
	private String grade;
	public MemberDto(String email, String password, String grade){
		this.email=email;
		this.password=password;
		this.grade=grade;
	}
	public String getEmail() {
		return this.email;
	}
	public String getPassword() {
		return this.password;
	}
	public String getGrade() {
		return this.grade;
	}
	 public MemberDto() {}
}
