package com.steno.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.steno.entity.Citizen;

@Repository
public interface CitizenRepo extends JpaRepository<Citizen, Integer>{

}
