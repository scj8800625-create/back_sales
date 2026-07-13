package com.example.demo.member.member.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.post.post.entity.Profiles;

@Repository
public interface ProfilesRepository extends JpaRepository<Profiles, Long>{


	boolean existsByEmail(String email);

	Profiles findByEmail(String email);

}
