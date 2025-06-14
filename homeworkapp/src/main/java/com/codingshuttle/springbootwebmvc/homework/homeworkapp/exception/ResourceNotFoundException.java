package com.codingshuttle.springbootwebmvc.homework.homeworkapp.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
