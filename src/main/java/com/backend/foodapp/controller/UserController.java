package com.backend.foodapp.controller;

import com.backend.foodapp.model.User;
import com.backend.foodapp.service.UserService;

import java.util.List;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(
                user.getUsername(),
                user.getEmail(),
                user.getPassword(),
                user.getRole());
    }
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
    
}
