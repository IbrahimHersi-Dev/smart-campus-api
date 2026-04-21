package com.smartcampus.exception;

// 403 - Sensor is in MAINTENANCE, cannot accept readings
public class SensorUnavailableException extends RuntimeException {
    public SensorUnavailableException(String message) { super(message); }
}
