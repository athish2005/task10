package com.example.task.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.task.Services.UserService;
import com.example.task.models.User;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@CrossOrigin
public class UserController {


    @Autowired
    UserService userservice;

   // display all employee details
    @GetMapping("/displayAll")
    public ResponseEntity<?> getallusers(){
        return ResponseEntity.ok(userservice.getallusers());

    }

  // display employee details by id
    @GetMapping("/display/{employeeId}")
    public ResponseEntity<?> getusersbyid(@PathVariable String employeeId) {
        return ResponseEntity.ok(userservice.getusersByid(employeeId));
    }
    
    // used to add employee details
    @PostMapping("/add")
    public ResponseEntity<?> adddetails(@RequestBody User user) {    
        return userservice.insertdetails(user);
    }
    

    
    
}
