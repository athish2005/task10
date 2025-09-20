package com.example.task.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.task.models.User;



public interface UserRepository extends MongoRepository<User, String>{

} 
    

