package com.movieflix.Service;

import java.util.List;

import com.movieflix.Entity.Movie;

public interface MovieService 
{
	public String addMovie(Movie mov);
	public List<Movie>viewMovie();
}
