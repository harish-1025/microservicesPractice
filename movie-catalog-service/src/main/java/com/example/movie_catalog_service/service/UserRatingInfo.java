package com.example.movie_catalog_service.service;

import com.example.movie_catalog_service.models.Rating;
import com.example.movie_catalog_service.models.UserRating;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;

@Service
public class UserRatingInfo {

    @Autowired
    private RestTemplate restTemplate;

    @CircuitBreaker(name = "ratingCB", fallbackMethod = "ratingFallback")
    public UserRating getUserRating(String userId) {

        return restTemplate.getForObject(
                "http://RATING-DATA-SERVICE/ratingsdata/user/" + userId,
                UserRating.class
        );
    }

    public UserRating ratingFallback(String userId, Throwable ex) {

        System.out.println("Rating fallback triggered: " + ex.getMessage());

        UserRating fallback = new UserRating();
        fallback.setUserRating(Arrays.asList(
                new Rating("0",0)
        )); // empty list

        return fallback;
    }

}
