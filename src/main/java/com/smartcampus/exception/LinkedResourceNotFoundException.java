package com.smartcampus.exception;

// 422 - Referenced resource (e.g. roomId) does not exist
public class LinkedResourceNotFoundException extends RuntimeException {
    public LinkedResourceNotFoundException(String message) { super(message); }
}
