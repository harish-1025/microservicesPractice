package com.example.movie_info_service.resources;

import com.example.movie_info_service.models.Movie;
import com.example.movie_info_service.models.MovieSummary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/movies")
public class MoviesResources {

    @Value("${api.key}")
    private String apiKey;

    @Autowired
    private RestTemplate restTemplate;


    @RequestMapping("/{movieId}")
    public Movie getMovieInfo(@PathVariable("movieId") String movieId) {

        MovieSummary movieSummary = restTemplate.getForObject(
                "http://www.omdbapi.com/?i=" + movieId + "&apikey=" + apiKey,
                MovieSummary.class
        );

        return new Movie(
                movieId,
                movieSummary.getTitle(),
                movieSummary.getPlot()
        );
    }

}
