package com.example.springsecurity.Controller;


import com.example.springsecurity.Dtos.LoginRequest;
import com.example.springsecurity.Dtos.LoginResponse;
import com.example.springsecurity.Service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class TokenController {
    @Autowired
    private JwtEncoder jwtEncoder;
    @Autowired
    private TokenService tokenService;


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> logi(@RequestBody LoginRequest loginRequest){
       var returnLogin= tokenService.verificaLogin(loginRequest);

       return ResponseEntity.ok().body(returnLogin);

    }


}
