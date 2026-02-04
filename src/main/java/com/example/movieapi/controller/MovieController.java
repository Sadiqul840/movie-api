package com.example.movieapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.movieapi.model.Movie;
import com.example.movieapi.service.MovieService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/movies")
public class MovieController {
	
	private final MovieService movieService;
	
	 public MovieController(MovieService movieService) {
	        this.movieService = movieService;
	    }
	
	 
	  @PostMapping
	    public ResponseEntity<Movie> addMovie(@Valid @RequestBody Movie movie) {
	        return ResponseEntity.ok(movieService.addMovie(movie));
	    }
	  
	  @GetMapping("/{id}")
	  public ResponseEntity<Movie>getMovieById(@PathVariable Long id){
		  return movieService.getMovieById(id)
				  .map(ResponseEntity::ok)
				  .orElse(ResponseEntity.notFound().build());
				 
		  
	  }
	 
}
