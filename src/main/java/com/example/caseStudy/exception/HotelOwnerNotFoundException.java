package com.example.caseStudy.exception;

public class HotelOwnerNotFoundException extends RuntimeException {

    public HotelOwnerNotFoundException(String message) {
        super(message);
    }
}