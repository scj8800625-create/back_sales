package com.example.demo.post.post.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class OAuthAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String provider;
    @Column(unique = true, nullable = false)
    private String providerId;

    @ManyToOne(fetch = FetchType.LAZY)
    private Users users;
    
}
