package com.shubham.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shubham.entity.Movie;
@Repository
public interface MovieRepo extends JpaRepository<Movie, Integer> {

}
