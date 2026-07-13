package com.example.demo.global;

public class CustomException extends RuntimeException {

    private final String message;
    private final Long id;

    public CustomException(String message, Long id) {
        super(message);
        this.message = message;
        this.id = id;
    }

    public String getMessageCode() {
        return message;
    }

    public Long getId() {
        return id;
    }
}
