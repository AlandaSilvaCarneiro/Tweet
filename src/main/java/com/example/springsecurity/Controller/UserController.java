package com.example.springsecurity.Controller;


import com.example.springsecurity.Dtos.DtosUser;


import com.example.springsecurity.Dtos.TokenBody;
import com.example.springsecurity.Entity.Roles;
import com.example.springsecurity.Entity.User;
import com.example.springsecurity.Repository.UserRepositoy;
import com.example.springsecurity.Service.ServiceUser;
import com.example.springsecurity.Service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtDecoders;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserRepositoy userRepositoy;

    @Autowired
    private ServiceUser serviceUser;

    @Autowired
    private TokenService tokenService;

    @Transactional
    @PostMapping
    public ResponseEntity<Void> crateUser(@RequestBody DtosUser userDto){
        serviceUser.salveUser(userDto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/lista")
    @PreAuthorize("hasAuthority('SCOPE_ADMIN')")
    public ResponseEntity<List<User>> listUser(){

        return  ResponseEntity.ok().body(serviceUser.listgetAll());


    }
}
