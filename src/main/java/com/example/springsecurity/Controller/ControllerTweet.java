package com.example.springsecurity.Controller;


import com.example.springsecurity.Dtos.DtosFeed;
import com.example.springsecurity.Dtos.DtosTweet;
import com.example.springsecurity.Dtos.ItensFeedDtos;
import com.example.springsecurity.Repository.TweetRepository;
import com.example.springsecurity.Service.ServiceTweet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tweet")
public class ControllerTweet {
    @Autowired
    private ServiceTweet serviceTweet;

    @Autowired
    private TweetRepository tweetRepository;


    @PostMapping
    public ResponseEntity<Void> salveTweet
            (@RequestBody DtosTweet dtosTweet, JwtAuthenticationToken jwtAuthenticationToken){
            serviceTweet.salveTw(dtosTweet,jwtAuthenticationToken);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTweet(@RequestParam("id") Long id,JwtAuthenticationToken token){
        serviceTweet.deleteIdTweet(id,token);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/feed")
    public ResponseEntity<DtosFeed> feed(@RequestParam(value = "page",defaultValue = "0") int page,
                                         @RequestParam(value = "pageSize",defaultValue = "10") int pageSize
                                         ){




            var  tweets = tweetRepository.findAll(
            PageRequest.of(page,pageSize, Sort.Direction.DESC,"creationTime"))
            .map(tweet
                    -> new ItensFeedDtos(tweet.getTweetId(),tweet
                    .getContent(),tweet.getUser().getUsername()));


        return ResponseEntity.ok().body(new DtosFeed(tweets.getContent(),page, pageSize, tweets.getTotalPages(), tweets.getTotalElements()));
    }


}
