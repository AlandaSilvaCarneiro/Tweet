package com.example.springsecurity.Dtos;

public record LoginResponse(Long expiresIn, String acessToken) {
}
