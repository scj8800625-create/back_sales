package com.example.demo.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.post.post.entity.Comments;
import com.example.demo.post.post.entity.Products;

@Repository
public interface CommentsRepository extends JpaRepository<Comments, Long>{


	List<Comments> findByProductsOrderByParent_IdAscCreatedatAsc(Products products);


}
