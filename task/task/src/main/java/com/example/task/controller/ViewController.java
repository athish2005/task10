package com.example.task.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
@CrossOrigin
public class ViewController {

    @GetMapping("/html")
    public String getindex() {
        return "index.html";
    }
    
    
}
