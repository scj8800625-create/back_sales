package com.example.demo.member.member.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.post.post.entity.Users;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long>{

	boolean existsByEmail(String email);
	Users findByEmail(String email);
}

