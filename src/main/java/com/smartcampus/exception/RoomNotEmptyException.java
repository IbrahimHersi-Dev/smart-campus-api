package com.smartcampus.exception;

// 409 - Room has sensors, cannot delete
public class RoomNotEmptyException extends RuntimeException {
    public RoomNotEmptyException(String message) { super(message); }
}
