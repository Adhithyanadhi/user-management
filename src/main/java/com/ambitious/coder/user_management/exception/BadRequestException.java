package com.ambitious.coder.user_management.exception;

import java.lang.RuntimeException;

public class BadRequestException extends RuntimeException{
    public BadRequestException(String message){ super(message); }
}