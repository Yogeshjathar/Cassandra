package com.Learning.Cassandra.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/welcome")
public class Home {

    @GetMapping
    public String welcome(){
        return "Welcome to cassandra project";
    }
}
