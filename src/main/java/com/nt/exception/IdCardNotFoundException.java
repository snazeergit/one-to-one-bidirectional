package com.nt.exception;

public class IdCardNotFoundException extends RuntimeException {
    public IdCardNotFoundException() {
        super();
    }

    public IdCardNotFoundException(String message) {
        super(message);
    }
}
