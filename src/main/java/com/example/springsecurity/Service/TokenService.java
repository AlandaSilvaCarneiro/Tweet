package com.example.springsecurity.Service;


import com.example.springsecurity.Dtos.LoginRequest;
import com.example.springsecurity.Dtos.LoginResponse;
import com.example.springsecurity.Entity.Roles;
import com.example.springsecurity.Entity.User;
import com.example.springsecurity.Repository.UserRepositoy;
import jdk.jshell.Snippet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TokenService {


    @Autowired
    private UserRepositoy userRepositoy;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private JwtEncoder jwtEncoder;

    public LoginResponse verificaLogin(LoginRequest loginRequest){
    var user = userRepositoy.findByUsername(loginRequest.userLogin());


      if(user.isEmpty() || !loginIsCorrect(user.get().getPassword(),loginRequest.password())){
            throw new BadCredentialsException("user or passowd is invalid!");
      }
        return tokenResponse(user.get().getUserId().toString());
    }


    public boolean loginIsCorrect( String passwordUser, String passwordRequest){
        return passwordEncoder.matches(passwordRequest,passwordUser);
    }

    public LoginResponse tokenResponse(String idUser){
        var now = Instant.now();
        var expirecsIn = 300L;
        var userscope = userRepositoy.findById(UUID.fromString(idUser)).orElseThrow(
                ()-> new ResponseStatusException(HttpStatus.NOT_FOUND));

        var scope = userscope.getRoles()
                .stream().map(Roles::getName).collect(Collectors.joining(" "));

        var claims = JwtClaimsSet.builder()
                .issuer("mybackend")
                .subject(idUser)
                .issuedAt(now)
                .expiresAt(now.plusSeconds(expirecsIn))
                .claim("scope",scope)
                .build();
        var jwtvalues= jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
        return new LoginResponse(expirecsIn,jwtvalues);

    }
    public Optional<User> recuperUserToken(JwtAuthenticationToken tokenRecupe){
        var userRetorno= userRepositoy.findById(UUID.fromString(tokenRecupe.getToken().getSubject()));
        if(!userRetorno.isPresent()){
            throw new ResponseStatusException(HttpStatusCode.valueOf(401));
        }
        return userRetorno;
    }

}
