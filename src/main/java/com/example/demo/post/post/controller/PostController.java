package com.example.demo.post.post.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import com.example.demo.post.post.entity.*;
import com.example.demo.repository.ProductsRepository;
import com.fasterxml.jackson.annotation.JsonIgnore;

import org.springframework.util.StringUtils;

import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;

import com.example.demo.Service.ProductsService;
import com.example.demo.member.member.controller.UserCacheService;
import com.example.demo.member.member.service.MemberService;
import com.example.demo.post.post.dto.Comments_insert;
import com.example.demo.post.post.dto.DelPRes;
import com.example.demo.post.post.dto.DeleteP;
import com.example.demo.post.post.dto.PISTATUS;
import com.example.demo.post.post.dto.Post_Dto;
import com.example.demo.post.post.dto.ProductCommentsDto;
import com.example.demo.post.post.dto.ProductId;
import com.example.demo.post.post.dto.ProductInsert;
import com.example.demo.post.post.dto.ProductNum;
import com.example.demo.post.post.dto.ProductRequest;
import com.example.demo.post.post.dto.ProductsAll;
import com.example.demo.post.post.dto.ProductsJoin;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class PostController {
	private final ProductsService productsService;
	private final UserCacheService userCacheService;
	private final MemberService memberservice;
	
	
	@Transactional
	@ResponseBody
    @PostMapping("/post/detail")
    public ProductRequest detail(@RequestBody ProductNum product, HttpSession session) {
		Products products = productsService.findByProductNumber(product.getProduct_number());
		Profiles profiles=null;
		
		String name = (String) session.getAttribute("name");
		System.out.println(name);
		
		if (name != null) {
			profiles =userCacheService.find(name);
			if(!profiles.getGrade().equals(products.getGrade())) {
				if(!profiles.getGrade().equals("ADMIN")&&!profiles.getGrade().equals("gold")){
				throw new RuntimeException("등급이 잘못되었습니다. 안되었습니다.");
				}
			}
		}else {
			if(products.getGrade()=="gold") {
				throw new RuntimeException("등급이 잘못되었습니다. 안되었습니다.");
			}
		}
		
		
		
    	ProductRequest productRequest = new ProductRequest(
    			products.getId(),
    			products.getProduct_number(),
    			products.getName(),
    			products.getSize(),
    			products.getPrice(),
    			products.getColor(),
    			products.getImage_url(),
    			products.getStock(),
    			products.getDescription(),
    			products.getpic_Grade()
    		);
    	
        return productRequest;
    }
	
	@Transactional
	@ResponseBody
    @PostMapping("/ADDP")
    public PISTATUS Insert_Proudct(@RequestBody ProductInsert product, HttpSession session) {
		Profiles profiles=null;
		if((String)session.getAttribute("name")!=null) {
			profiles =userCacheService.find((String)session.getAttribute("name"));
		}else {
			return new PISTATUS(product.getProduct_number(),"lng");
		}
		
		if(!profiles.getGrade().equals("ADMIN")) {
			return new PISTATUS(product.getProduct_number(),"gng");
		}
		Products products = new Products(product.getProduct_number(), product.getName(), product.getSize(), product.getPrice(), product.getColor(), 
	    		product.getImage_url(), product.getStock(), product.getDescription(), product.getPic_grade(), product.getPic_grade());
		products = productsService.save(products);
			
        return new PISTATUS(products.getProduct_number(), products.getName(), products.getSize(), products.getPrice(), products.getColor(), 
        		products.getImage_url(), products.getStock(), products.getDescription(), products.getpic_Grade(), products.getCreated_at(), "ok");
    }
	
	@Transactional
	@ResponseBody
    @PostMapping("/comments/insert")
    public Comments comments_insert(@RequestBody Comments_insert product, HttpSession session) {
		Profiles profiles=null;
		if((String)session.getAttribute("name")!=null) {
			profiles =userCacheService.find((String)session.getAttribute("name"));
		}else {
			throw new RuntimeException("로그인이 되지 않았습니다.");
		}
		
		Users c_users = memberservice.findById(profiles.getUsers().getId());
		System.out.println("1a"+profiles.getUsers().getId());
		Users p_users = null;
		if(product.getParent_id()!=null) {
			p_users= memberservice.findById(product.getParent_id());
		}
		System.out.println("2a"+product.getParent_id());
		Products products = memberservice.findBy_Id(product.getProduct_id());
		Comments re_comments=null;
		Comments comments=null;
		if(product.getReply_id()!=null) {
			re_comments = memberservice.find_ById(product.getReply_id());
			comments = new Comments(	
					  p_users,
					  c_users,
					  products,
					  product.getContent(),
					  product.getImage_url(),
					  profiles.getEmail(),
					  LocalDateTime.now(),
					 // product.getReply_id(),
					  re_comments);
			comments = memberservice.commentsave(comments);
		}else {
			re_comments = new Comments();
			/*comments = new Comments(	
					  p_users,
					  c_users,
					  products,
					  product.getContent(),
					  product.getImage_url(),
					  profiles.getEmail(),
					  LocalDateTime.now()
					  );*/
			comments = new Comments(	
					  p_users,
					  c_users,
					  products,
					  product.getContent(),
					  product.getImage_url(),
					  profiles.getEmail(),
					  LocalDateTime.now(),
					  re_comments);
			
			     comments = memberservice.commentsave(comments);
				//comments.setF_id(comments.getId());
				comments.getParent().setId(comments.getId());
			
		}
		
		
		
		

		
		
  
        return comments;
    }
	
	@Transactional
	@ResponseBody
    @PostMapping("/comments")
    public List<ProductCommentsDto> comments(@RequestBody ProductId product, HttpSession session) {
		System.out.println("댓글id는 " +product.getProduct_id());
		Products products = productsService.findById(product.getProduct_id());
		
		List<Comments> comments = memberservice.findByProducts(products);
		if(comments==null) {
			throw new RuntimeException("댓글이 없습니다.");
		}
		List<ProductCommentsDto> pcd= new ArrayList<>();
		ProductCommentsDto reply=null;
		for(int i = 0; i < comments.size() ; i++) {
			if(comments.get(i).getP_users()==null) {
			 
			reply= new ProductCommentsDto(	   
					comments.get(i).getId(),
				       comments.get(i).getContent(),
				       comments.get(i).getUser_email(),
				       comments.get(i).getC_users().getId(),
				       comments.get(i).getImage_url(),
				       comments.get(i).getCreatedat(),
				       comments.get(i).getParent().getId()
				       );
			
			  pcd.add(reply);
			
			  }else {	 
			 	reply = new ProductCommentsDto(	   
						   comments.get(i).getId(),
					       comments.get(i).getContent(),
					       comments.get(i).getUser_email(),
					       comments.get(i).getC_users().getId(),
					       comments.get(i).getImage_url(),
					       comments.get(i).getP_users().getId(),
					       comments.get(i).getCreatedat(),
					       comments.get(i).getParent().getId(),
					       pcd.get(i-1));
			 	pcd.add(reply);
			 	//pcd.get(i).setRelies(pcd.get(i-1));
						
			}
		}
  
        return pcd;
    }	
	
	@Transactional
	@ResponseBody
    @PutMapping("/PUTA")
    public PISTATUS Put_Proudct(@RequestBody ProductInsert product, HttpSession session) {
		Profiles profiles=null;
		if((String)session.getAttribute("name")!=null) {
			profiles =userCacheService.find((String)session.getAttribute("name"));
		}else {
			throw new RuntimeException("로그인이 되지 않았습니다.");
		}
		
		if(!profiles.getGrade().equals("ADMIN")) {
			throw new RuntimeException("운영자id가 아닙니다.");
		}
		System.out.println(product.getProduct_number());
		Products products = productsService.findByProductNumber(product.getProduct_number());
	
	
				products.setProductNumber(product.getProduct_number());
				products.setName(product.getName());
				products.setSize(product.getSize());
				products.setPrice(product.getPrice());
				products.setColor(product.getColor());
				products.setImage_url(product.getImage_url());
				products.setStock(product.getStock());
				products.setDescription(product.getDescription());
				products.setPic_grade(product.getPic_grade());
				products.setGrade(product.getPic_grade());
				products.setCreated_at(LocalDateTime.now());
				
				productsService.save(products);
				
				PISTATUS Pistatus =new PISTATUS(products.getProduct_number(), products.getName(), products.getSize(), 
		        		products.getPrice(), products.getColor(), 
		        		products.getImage_url(), products.getStock(), products.getDescription(), 
		        		products.getpic_Grade(), products.getCreated_at(), "ok");
	
		
			
        return Pistatus;
    }
	
	@Transactional
	@ResponseBody
    @PostMapping
    public List<Post_Dto>  Main(@RequestBody ProductsJoin product, HttpSession session) {
		List<Products> products = productsService.findAll();
		if(products.isEmpty()) {
			throw new RuntimeException("없음.");
		}
		//String name = (String)session.getAttribute("name");
		//System.out.println(name);
		Profiles profiles=null;
		if((String)session.getAttribute("name")!=null) {
			
			profiles =userCacheService.find((String)session.getAttribute("name"));
		}
		//System.out.println(profiles.getGrade());
	//	System.out.println(product.getName());
		for(int i=products.size()-1; i>=0;i--) {
			
			if((product.getName()!=null)&&(!products.get(i).getName().contains(product.getName()))){
				System.out.println(product.getColor());
				products.remove(i);
			}
			else if((product.getSize()!=null)&&(!products.get(i).getSize().contains(product.getSize()))){
				System.out.println(product.getSize());
				products.remove(i);
			}else if((product.getColor()!=null)&&(!products.get(i).getColor().contains(product.getColor()))){
				System.out.println(product.getColor());
				products.remove(i);
			}else if((product.getProduct_number()!=null)&&(!products.get(i).getProduct_number().contains(product.getProduct_number()))){
				System.out.println(product.getId());
				products.remove(i);
			}else if((product.getMinPrice()!=null)&&(products.get(i).getPrice()< Long.parseLong(product.getMinPrice()))){
				System.out.println(product.getMinPrice());
				products.remove(i);
			}else if((product.getMaxPrice()!=null)&&(products.get(i).getPrice()> Long.parseLong(product.getMaxPrice()))){
				System.out.println(product.getMaxPrice());
				products.remove(i);
			}
		    
			
		}
		List<Post_Dto> post = new ArrayList();
		if(products.isEmpty()) {
			return post;
		}
		for(int i=products.size()-1; i>=0;i--) {
			if(profiles!=null) {
			if((!profiles.getGrade().equals(products.get(i).getGrade()))){
				if(products.get(i).getGrade().equals("gold")&&!profiles.getGrade().equals("ADMIN")) {
					products.remove(i);
				}
				
			}
			}else {
				if(products.get(i).getGrade().equals("gold")) {
					products.remove(i);
				}
			
			}				
		}
		Post_Dto PostR = null;
		for(int i=0; i<products.size();i++) {
			 PostR=	new Post_Dto(products.get(i).getId(),products.get(i).getProduct_number(),products.get(i).getName(), products.get(i).getSize(), products.get(i).getPrice(), 
					products.get(i).getColor(), products.get(i).getImage_url(), products.get(i).getStock(), 
					products.get(i).getDescription(), products.get(i).getpic_Grade(),LocalDateTime.now());
			post.add(PostR);
		//System.out.println(products.get(i).getpic_Grade());
		}
		
        return post;
    }
    
    
	@Transactional
	@ResponseBody
    @DeleteMapping("/POST/product")
    public DelPRes Delete_Proudct(@RequestBody DeleteP product, HttpSession session) {
		Profiles profiles=null;
		String name = (String) session.getAttribute("name");

		if (name != null) {
			profiles =userCacheService.find(name);
		}else {
			System.out.println((String)session.getAttribute("name"));
			return new DelPRes("ng");
		}
		
		if(!profiles.getGrade().equals("ADMIN")) {
			return new DelPRes("ang");
		}
		
		List<Products> products = productsService.findAll(); 
		if(products == null) {
			throw new RuntimeException("없음.");
		}
		productsService.deltebyProductNumber(product.getProduct_number());	
		
		return new DelPRes("success");
	}
}
