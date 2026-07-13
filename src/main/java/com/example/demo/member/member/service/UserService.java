package com.example.demo.member.member.service;

import org.springframework.stereotype.Service;

import com.example.demo.member.member.Repository.UsersRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.member.member.dto.*;
import com.example.demo.post.post.entity.Users;
@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UsersRepository userRepository;

    public Users save(Users user) {

        return userRepository.save(user);

    }

    @Cacheable(value = "users", key = "#id")
    @Transactional(readOnly = true)
    public Users find(Long id) {

        System.out.println("DB 조회");

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("사용자를 찾을 수 없습니다."));
    }

}
