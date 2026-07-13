package com.example.demo.member.member.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;

import com.example.demo.member.member.Repository.ProfilesRepository;
import com.example.demo.member.member.Repository.UsersRepository;
import com.example.demo.repository.Cart_ItemsRepository;
import com.example.demo.repository.ProductsRepository;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Order;
import lombok.RequiredArgsConstructor;

import com.example.demo.post.post.entity.*;
import com.example.demo.repository.*;

@RequiredArgsConstructor
@Service
public class MemberService {
	private final UsersRepository userRepository;
	private final ProfilesRepository profilesRepository;
	private final Cart_ItemsRepository cartrepo;
	private final ProductsRepository productsRepository;
	private final CommentsRepository commentsRepository;
	public Users save(Users reg_member) {
		// TODO Auto-generated method stub

		Users member = userRepository.save(reg_member);
			 return member;
		
	}
	
	public Cart_Items save(Cart_Items cartItem) {
		// TODO Auto-generated method stub

		Cart_Items cart_Items = cartrepo.save(cartItem);
			 
		return cart_Items;
		
	}
	public Profiles save(Profiles profile) {
		// TODO Auto-generated method stub
		Profiles profiles = profilesRepository.save(profile);
		return profiles;
	}


	public boolean existsByEmail(String email) {
		// TODO Auto-generated method stub
		
		return userRepository.existsByEmail(email);
	}


	public boolean existsByprofileEmail(String email) {
		// TODO Auto-generated method stub
		return profilesRepository.existsByEmail(email);
	}


	public Users findByemail(String email) {
		// TODO Auto-generated method stub
		return userRepository.findByEmail(email);
	}


	public List<Profiles> findAll() {
		// TODO Auto-generated method stub
		return profilesRepository.findAll();
	}


	public Profiles findByemails(String email) {
		// TODO Auto-generated method stub
		return profilesRepository.findByEmail(email);
	}


	public List<Cart_Items> cart_findByUsers(Users user) {
		// TODO Auto-generated method stub
		return cartrepo.findByUsers(user);
	}

	public void remove(Cart_Items cartitem) {
		// TODO Auto-generated method stub
		cartrepo.delete(cartitem);
	}

	public List<Comments> findByProducts(Products products) {
		// TODO Auto-generated method stub
		
		return commentsRepository.findByProductsOrderByParent_IdAscCreatedatAsc(products);
	}

	public Users findById(Long id) {
		// TODO Auto-generated method stub
		Optional<Users> users = userRepository.findById(id);
		if(users==null) {
			throw new RuntimeException("유저없음");
		}
		return users.get();
	}

	public Products findBy_Id(Long product_id) {
		// TODO Auto-generated method stub
		Optional<Products> products = productsRepository.findById(product_id);
		if(products==null) {
			throw new RuntimeException("물건없음");
		}
		return products.get();
	}

	public Comments find_ById(Long reply_id) {
		// TODO Auto-generated method stub
		return commentsRepository.findById(reply_id).get();
	}

	public Comments commentsave(Comments comments) {
		// TODO Auto-generated method stub
		return commentsRepository.save(comments);
		
	}
}
