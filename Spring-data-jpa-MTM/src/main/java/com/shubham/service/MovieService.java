package com.shubham.service;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shubham.entity.Actor;
import com.shubham.entity.Movie;
import com.shubham.repo.ActorRepo;
@Service
public class MovieService {
	
	@Autowired
	private ActorRepo actorRepo;
	
	public void insertMovie()
	{
		Movie movie1 = new Movie();
	    movie1.setMovieName("HIT 3");
	    movie1.setMovieType("Action");

	    Movie movie2 = new Movie();
	    movie2.setMovieName("Makkhi");
	    movie2.setMovieType("Romantic and Dramatic");

	    Actor actor1 = new Actor();
	    actor1.setActorName("Natural Star Nani");
	    actor1.setActorAge(35);
	    actor1.setMovie(Arrays.asList(movie1, movie2));

	    Actor actor2 = new Actor();
	    actor2.setActorName("Samantha Prabhu");
	    actor2.setActorAge(25);
	    actor2.setMovie(Arrays.asList(movie2));

	    actorRepo.save(actor1);
	    actorRepo.save(actor2);

	    System.out.println("Records inserted...");
		
	}

}
