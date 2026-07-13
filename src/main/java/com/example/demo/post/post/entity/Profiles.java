package com.example.demo.post.post.entity;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(name = "profiles")
@AllArgsConstructor
@NoArgsConstructor
public class Profiles {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	 
	 @JoinColumn(name = "User_ID",unique = true)
	@ManyToOne(fetch = FetchType.LAZY)
    private Users users;
    
	@Column(unique = true, nullable = false)
    private String email;
    
    private String grade;
    
    private String pic_grade;
    
    private LocalDateTime updated_date;
    public Profiles(Users users, String email, String grade,String pic_grade, LocalDateTime updated_date) {
    	this.users=users;
    	this.email=email;
    	this.grade=grade;
    	this.pic_grade=pic_grade;
    	this.updated_date=updated_date;
    }
    

}
