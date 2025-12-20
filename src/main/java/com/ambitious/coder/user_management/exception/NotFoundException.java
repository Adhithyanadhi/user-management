package com.ambitious.coder.user_management.exception;

import java.lang.RuntimeException;

public class NotFoundException extends RuntimeException{
    public NotFoundException(String message){ super(message); }
}