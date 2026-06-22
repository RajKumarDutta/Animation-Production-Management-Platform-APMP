package com.rdutta.productionservice.common.exception;

public class ShotNotFoundException extends RuntimeException {
    public ShotNotFoundException(String message) {
        super(message);
    }
}
