package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.post.post.dto.ProductRequest;
import com.example.demo.post.post.entity.Cart_Items;
import com.example.demo.post.post.entity.Products;
import com.example.demo.repository.Cart_ItemsRepository;
import com.example.demo.repository.ProductsRepository;

import lombok.RequiredArgsConstructor;




@RequiredArgsConstructor
@Service
public class ProductsService {
	private final ProductsRepository productsRepository;
	private final Cart_ItemsRepository cart_ItemsRepository;
	public Products findByProductNumber(String product_number) {
		// TODO Auto-generated method stub
		Optional<Products> products = productsRepository.findByProductNumber(product_number);
		if(products.isEmpty()) {
			throw new RuntimeException("products가 없습니다.");
		}
		
		
		return products.get();
	}
	public List<Products> findAll() {
		// TODO Auto-generated method stub
		 List<Products> products = productsRepository.findAll();
			
		return products;
	}
	public Products save(Products products) {
		// TODO Auto-generated method stub
		return productsRepository.save(products);
	}
	public void deltebyProductNumber(String product_number) {
		// TODO Auto-generated method stub
		
		productsRepository.deleteByProductNumber(product_number);
	}

	public Cart_Items findByProducts(Products products) {
		// TODO Auto-generated method stub
		return cart_ItemsRepository.findByProducts(products);
	}
	public Products findById(Long id) {
		// TODO Auto-generated method stub
		Optional<Products> products =productsRepository.findById(id);
		if(products.isEmpty()) {
			throw new RuntimeException("products가 없습니다.");
		}
		return productsRepository.findById(id).get();
	}
	public Cart_Items find_ById(Long id) {
		// TODO Auto-generated method stub
		Optional<Cart_Items> cart_item = cart_ItemsRepository.findById(id);
		if(cart_item.isEmpty()) {
			throw new RuntimeException("products가 없습니다.");
		}
		return cart_item.get();
	}
	

	  
}
