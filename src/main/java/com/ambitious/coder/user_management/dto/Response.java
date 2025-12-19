package com.ambitious.coder.user_management.dto;

public record Response<T>(String message, T data) {};