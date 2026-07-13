package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.post.post.entity.Cart_Items;
import com.example.demo.post.post.entity.Products;
import com.example.demo.post.post.entity.Users;

@Repository
public interface Cart_ItemsRepository extends JpaRepository<Cart_Items, Long>{

	List<Cart_Items> findByUsers(Users users);


	Cart_Items findByProducts(Products products);



}
