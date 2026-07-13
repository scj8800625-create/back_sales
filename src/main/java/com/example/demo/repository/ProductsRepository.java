package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.post.post.entity.Products;
import com.example.demo.post.post.entity.Users;


@Repository
public interface ProductsRepository extends JpaRepository<Products, Long>{


	Optional<Products> findByProductNumber(String product_number);

	void deleteByProductNumber(String product_number);



}
