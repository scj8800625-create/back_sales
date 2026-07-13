package com.example.demo.global;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;

import com.example.demo.member.member.service.MemberService;
import com.example.demo.post.post.entity.Profiles;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;


@Configuration
	public class CacheInitConfig {

	    @Bean
	    @DependsOn("caffeineCacheManager")
	    public CommandLineRunner initCache(
	            MemberService memberService,
	            @Qualifier("caffeineCacheManager")CacheManager cacheManager
	    ) {
	    	
	        return args -> {

	            List<Profiles> users = memberService.findAll();
	           
	            Cache cache = cacheManager.getCache("appConfig");
	            if (cache != null) {
	            for (Profiles user : users) {
	                cache.put(
	                    user.getEmail(),
	                    user
	                );
	                System.out.println(user.getGrade());
	              }
	            }
	        };
	    }
	}

