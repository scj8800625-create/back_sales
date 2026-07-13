package com.example.demo.global;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.member.member.dto.MemberResDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<MemberResDTO> handle(CustomException e) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new MemberResDTO(e.getMessageCode(), e.getId()));
    }
}
