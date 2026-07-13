package com.example.demo.member.member.controller;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

import com.example.demo.post.post.entity.Profiles;


@Service
public class UserCacheService {

    private final CacheManager cacheManager;

    public UserCacheService( @Qualifier("caffeineCacheManager")CacheManager cacheManager) {
        this.cacheManager = cacheManager;
    }


    // 추가 / 수정
    public void save(Profiles user) {

        Cache cache = cacheManager.getCache("appConfig");

        if (cache != null) {
            cache.put(user.getEmail(), user);
        }
    }


    // 조회
    public Profiles find(String getEmail) {

        Cache cache = cacheManager.getCache("appConfig");

        if (cache != null) {
            return cache.get(getEmail, Profiles.class);
        }

        return null;
    }


    // 삭제
    public void delete(String id) {

        Cache cache = cacheManager.getCache("appConfig");

        if (cache != null) {
            cache.evict(id);
        }
    }
}