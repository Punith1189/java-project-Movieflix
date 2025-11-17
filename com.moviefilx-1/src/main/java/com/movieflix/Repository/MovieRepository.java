package com.movieflix.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movieflix.Entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Integer> 
{
	

}
