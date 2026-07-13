package com.example.demo.member.member.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.Service.ProductsService;
import com.example.demo.global.CustomException;
import com.example.demo.global.CacheInitConfig;
import com.example.demo.member.member.dto.CarUDTO;
import com.example.demo.member.member.dto.Cares;
import com.example.demo.member.member.dto.CartDelDto;
import com.example.demo.member.member.dto.CartDto;
import com.example.demo.member.member.dto.CartDtoRes;
import com.example.demo.member.member.dto.Cart_in;
import com.example.demo.member.member.dto.MemberDto;
import com.example.demo.member.member.dto.MemberLoginDto;
import com.example.demo.member.member.dto.MemberResDTO;
import com.example.demo.member.member.service.MemberService;
import com.example.demo.post.post.dto.ProductRequest;
import com.example.demo.post.post.entity.Products;
import com.example.demo.post.post.entity.Profiles;
import com.example.demo.post.post.entity.Users;

import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.example.demo.post.post.entity.*;



@RequiredArgsConstructor
@Controller
public class MemberController {
	private final MemberService memberService;
	private final UserCacheService userCacheService;
	private final ProductsService productsService;
	@Transactional
	@ResponseBody
	@PostMapping("/member/signup")
	public MemberResDTO signUp(@Valid @RequestBody MemberDto mem) {
		Users reg_member = new Users(mem.getEmail(), mem.getPassword());

		try {
			reg_member = memberService.save(reg_member);
		} catch (DataIntegrityViolationException e) {
			throw new CustomException("udid", reg_member.getId());
		}

		/*
		 * if(memberService.existsByEmail(reg_member.getEmail())){ return new
		 * MemberResDTO("udid",reg_member.getId()); }
		 */

		if (reg_member == null) {
			return new MemberResDTO("fail", null);
		}
		Profiles profile = new Profiles(reg_member, mem.getEmail(), mem.getGrade(),mem.getGrade(), LocalDateTime.now());
		Profiles profiles;
		try {
			profile = memberService.save(profile);
			profiles = userCacheService.find(mem.getEmail());
			if(profiles==null) {
				userCacheService.save(profile);
				profiles = userCacheService.find(mem.getEmail());
			}
		} catch (DataIntegrityViolationException e) {
			throw new CustomException("pdid", reg_member.getId());
		}

		if (profile == null) {
			
			return new MemberResDTO("fail", null);
		}
		
		
		return new MemberResDTO("success",profiles.getId(), profiles.getEmail());

	}

	@Transactional
	@ResponseBody
	@PostMapping("/member/info")
	public MemberResDTO signInfo(@Valid @RequestBody MemberDto mem) {
		System.out.println("가입");

		Users reg_member = new Users(mem.getEmail(), mem.getPassword());
		if (reg_member == null) {
			return new MemberResDTO("fail", null);
		}
		reg_member = memberService.save(reg_member);
		if (reg_member == null) {
			return new MemberResDTO("fail", null);
		} else {
			return new MemberResDTO("success", reg_member.getId());
		}
	}
	
	@GetMapping("/user/login")
	public String relog() {
		
	    return "redirect:http://localhost:3000/login";

	}
	@Transactional
	@PostMapping("/member/cart")
	@ResponseBody
	public Cares cart(HttpSession session ) {
		
		Profiles profiles=null;
		if((String)session.getAttribute("name")!=null) {
			
			profiles =userCacheService.find((String)session.getAttribute("name"));
		}
		System.out.println(profiles.getGrade());
		if(profiles==null) {
			return new Cares("ng");
		}
		
		Users user = memberService.findByemail(profiles.getEmail());	
		List<Cart_Items> cartitem = memberService.cart_findByUsers(user);
		if(cartitem==null) {
			return new Cares("ng");
		}
		List<CartDtoRes> car = new ArrayList<>();
		for(int i=0; i< cartitem.size();i++) {
			car.add(new CartDtoRes(cartitem.get(i).getProducts().getName(), 
					cartitem.get(i).getId(),
					cartitem.get(i).getUsers().getId(),
					cartitem.get(i).getProducts().getProduct_number(),
					cartitem.get(i).getQuantity(),
					cartitem.get(i).getPrice(),cartitem.get(i).getPic_grade()));
		}
		
		
				
	    return new Cares(car);

	}
	@Transactional
	@ResponseBody
	@PostMapping("/member/cart/insert")
	public Cart_in cart_insert( HttpSession session, @Valid @RequestBody CartDto mem) {
		System.out.print(mem.getProduct_number());
		Profiles profiles=null;
		if((String)session.getAttribute("name")!=null) {
			
			profiles =userCacheService.find((String)session.getAttribute("name"));
		}
		Users user = memberService.findByemail(profiles.getEmail());	
		
		Products products = productsService.findByProductNumber(mem.getProduct_number());
		
		
		Cart_Items cartitem = new Cart_Items(user, products, mem.getQuantity(), products.getPrice(), products.getGrade());
		
		cartitem = memberService.save(cartitem);
		
		
		if(cartitem==null) {
			return new Cart_in("ng");
		}
		
				
	    return new Cart_in(
	       cartitem.getId(),
	       products.getProduct_number(),
	       products.getName(),
	       products.getSize(),
	       products.getPrice(),
	       products.getColor(),
	       "",
	       products.getStock(),
	       products.getDescription(),
	       LocalDateTime.now(),
	       products.getpic_Grade());

	}
	
	@Transactional
	@ResponseBody
	@PutMapping("/member/cart/update")
	public Cart_in cart_update( HttpSession session, @Valid @RequestBody CarUDTO mem) {
		
		Profiles profiles=null;
		if((String)session.getAttribute("name")!=null) {
			
			profiles =userCacheService.find((String)session.getAttribute("name"));
		}
			
		Cart_Items cartitem = productsService.find_ById(mem.getId());
		Products products = productsService.findById(cartitem.getProducts().getId());
		
		
				
		cartitem.setQuantity(mem.getQuantity());

				
		
		cartitem = memberService.save(cartitem);
		
		
		if(cartitem==null) {
			return new Cart_in("ng");
		}
		
				
	    return new Cart_in(
	       cartitem.getId(),
	       products.getProduct_number(),
	       products.getName(),
	       products.getSize(),
	       products.getPrice(),
	       products.getColor(),
	       "",
	       products.getStock(),
	       products.getDescription(),
	       LocalDateTime.now(),
	       products.getpic_Grade());

	}
	@Transactional
	@ResponseBody
	@DeleteMapping("/member/cart/delete")
	public  ResponseEntity<?> cart_delete( HttpSession session, @Valid @RequestBody CartDelDto mem) {
		
		Profiles profiles=null;
		if((String)session.getAttribute("name")!=null) {
			
			profiles =userCacheService.find((String)session.getAttribute("name"));
		}
			
		
		
		Cart_Items cartitem = productsService.find_ById(mem.getId());
				
	
		 memberService.remove(cartitem);
		
		
		
				
		 return ResponseEntity.ok(
		            Map.of(
		                "status", "ok",
		                "message", "로그아웃 성공"
		            )
		        );

	}
	@GetMapping("/me")
	public Object me(HttpSession session) {
		
	    return session.getAttribute("userId");

	}
	
	@PostMapping("/logout")
	public ResponseEntity<?> logout(HttpSession session) {

	    session.invalidate();

	    return ResponseEntity.ok(
	            Map.of(
	                "status", "ok",
	                "message", "로그아웃 성공"
	            )
	        );

	}
	
	@Transactional
	@PostMapping("/member/login")
	@ResponseBody
	public ResponseEntity<Map<String, Object>>  login(HttpSession session, @Valid @RequestBody MemberLoginDto mem) {
		Users users = memberService.findByemail(mem.getEmail());
		
		if(users==null) {
			return ResponseEntity.ofNullable(Map.of("status", "nu"));
		}
		if(!users.getEmail().equals(mem.getEmail())||!users.getPassword().equals(mem.getPassword())){
			return ResponseEntity
            .status(HttpStatus.UNAUTHORIZED)
            .body(Map.of("status", "ng"));
		}
	    session.setAttribute("name", mem.getEmail());
	    
	    
	    Profiles profiles = userCacheService.find(mem.getEmail());
	    System.out.println(profiles.getGrade());
		
	    if(profiles==null) {
			profiles = memberService.findByemails(mem.getEmail());
			userCacheService.save(profiles);
			profiles = userCacheService.find(mem.getEmail());
		}
		
		
		return ResponseEntity.ok(
			    Map.of(
			    		"status", "ok",
			    		"pic_grade", profiles.getPic_grade(),
			    		"email", mem.getEmail()
			      
			    )
			);
	}
}
