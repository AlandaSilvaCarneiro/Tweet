package com.example.springsecurity.Service;


import com.example.springsecurity.Dtos.DtosTweet;
import com.example.springsecurity.Entity.Roles;
import com.example.springsecurity.Entity.Tweet;
import com.example.springsecurity.Repository.TweetRepository;
import com.example.springsecurity.Repository.UserRepositoy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
public class ServiceTweet {
    @Autowired
    private UserRepositoy userRepositoy;

    @Autowired
    private TweetRepository tweetRepository;

    public void salveTw(DtosTweet dtosTweet, JwtAuthenticationToken jwtAuthenticationToken) {
        var user = userRepositoy.findById(UUID.fromString(jwtAuthenticationToken.getName())).orElseThrow(
                ()-> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );
        var tweetEntity = new Tweet(
                user,
                dtosTweet.content()

        );
       tweetRepository.save(tweetEntity);
    }

    public void deleteIdTweet(Long id,JwtAuthenticationToken token) {
        var tweet = tweetRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));

        var user =userRepositoy.findById(UUID.fromString(token.getName()))
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));

        var userIsAdmin = user.getRoles().stream().anyMatch(
                roles -> roles.getName().equalsIgnoreCase(Roles.Values.ADMIN.name())
        );


        if(userIsAdmin || tweet.getUser().getUserId().equals(UUID.fromString(token.getToken().getSubject()))){
                tweetRepository.deleteById(id);

        }else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

    }
}
