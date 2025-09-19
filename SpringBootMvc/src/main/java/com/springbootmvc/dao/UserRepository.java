package com.springbootmvc.dao;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.springbootmvc.entity.User;

public interface UserRepository extends CrudRepository<User, Integer>{
public List<User> findByUserName(String userName);
public List<User> findByCity(String city);
public List<User> findByCity(String city,Sort sort);
//public List<User> findAndSort(String city,Sort sort); deprecated

public List<User> findByUserNameAndCity(String userName,String city);
public List<User> findByUserNameStartingWith(String prefix);

@Query("SELECT u FROM User u")
public List<User> getAllUsers();

@Query("SELECT U FROM User U WHERE U.userName= :n")
public List<User> getAllUserByName(@Param("n") String userName);

@Query("SELECT new User(U.userName,U.city) FROM User U WHERE U.userName= :n")
public List<User> getUserByNameAndCity(@Param("n") String userName);

@Query(value="SELECT * FROM USER",nativeQuery=true)
public List<User> getAllUsers1();

@Query(value="SELECT * FROM USER WHERE user_name=:n",nativeQuery=true)
public List<User> getAllUsers2(@Param("n") String userName);

}
