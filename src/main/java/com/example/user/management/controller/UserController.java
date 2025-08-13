package com.example.user.management.controller;

import com.example.user.management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    ResponseEntity<?>getAllUsers(){
        return new ResponseEntity<>(this.userService.getAllUserDetails(), HttpStatus.OK);
    }
}
