package com.example.task.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.example.task.models.User;
import com.example.task.repository.UserRepository;

@Service
@CrossOrigin
public class UserService {

    @Autowired
    UserRepository userRepository;

    // get all employee information
    public ResponseEntity<?> getallusers(){
        return ResponseEntity.ok(userRepository.findAll());
    }

    // get employee information by id
    public ResponseEntity<?> getusersByid(String employeeId){
        return ResponseEntity.ok(userRepository.findById(employeeId));
    }
    
    //add details
    public ResponseEntity<?> insertdetails(User user){
        userRepository.save(user);
        return ResponseEntity.ok(user);
    }
}
