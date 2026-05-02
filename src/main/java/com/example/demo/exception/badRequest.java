package com.example.demo.exception;

public class badRequest extends RuntimeException {
    public badRequest(String message) {
        super(message);
    }

}
