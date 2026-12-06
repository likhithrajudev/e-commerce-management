package com.ecommerce.user.controller;


import com.ecommerce.user.dto.UserResponseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.user.dto.UserRequestService;
import com.ecommerce.user.model.User;
import com.ecommerce.user.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController 
public class SecurityController {

    private final UserService service;

    public SecurityController(UserService service){
        this.service = service;
    }

    @GetMapping
    public String getSessionId(HttpServletRequest request) {
        HttpSession session = request.getSession();
        return session.getId();
    }

    @PostMapping ("/register")
    public ResponseEntity<?> addUser(@RequestBody UserRequestService user){
        UserResponseService newUser =  service.register(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }

    @PostMapping ("/login")
    public String enter(User user){
        return "SUCCESS";
    }
}
