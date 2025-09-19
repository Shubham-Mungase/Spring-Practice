package com.shubham.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubham.entity.Actor;

public interface ActorRepo extends JpaRepository<Actor, Integer> {

}
