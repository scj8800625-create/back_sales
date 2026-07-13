package com.example.demo.global;

import com.example.demo.member.member.controller.MemberController;
import com.example.demo.member.member.service.MemberService;
import com.example.demo.post.post.entity.Users;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.time.Duration;

@Configuration
@EnableCaching
public class CacheConfig {

	@Bean("caffeineCacheManager")
	@Primary
    public CacheManager cacheManager() {
    	CaffeineCacheManager manager =
    			new CaffeineCacheManager("appConfig");
    	manager.setCaffeine(Caffeine.newBuilder().maximumSize(100000));
    			//.expireAfterAccess(30,TimeUnit.MINUTES));
		return manager;
    }
    
}
