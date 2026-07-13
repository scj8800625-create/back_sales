package com.example.demo.member.member.dto;

import lombok.Getter;

@Getter
public class MemberCacheDto {

    private String grade;

    private String id;
    
    public MemberCacheDto(String id, String grade) {
        this.grade = grade;
        this.id=id;
      
    }

    public String GetId() {
    	return id;
    }

    public String GetGrade() {
        return grade;
    }

	public String getId() {
		// TODO Auto-generated method stub
		return null;
	}


}