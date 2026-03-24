package com.example;

public class WrongNumberException extends RuntimeException {
    public WrongNumberException(String msg) {
        super(msg);
    }
}
