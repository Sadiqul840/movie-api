package com.example.movieapi.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.movieapi.model.Movie;

@Service
public class MovieService {
	
	private final List<Movie>movies=new ArrayList<>();
	private long idCounter=1L;
	
	public Movie addMovie(Movie movie) {
		movie.setId(idCounter++);
		movies.add(movie);
		return movie;
	}
	
	public Optional<Movie> getMovieById(Long id){
		
		return movies.stream()
				.filter(movie->movie.getId().equals(id))
				.findFirst();
		
	}
	
}
