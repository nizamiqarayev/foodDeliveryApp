package com.backend.foodapp.service;

import com.backend.foodapp.model.Restaurant;
import com.backend.foodapp.model.User;
import com.backend.foodapp.repository.UserRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String username, String email, String password, String role) {
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(password); // TODO: hash this later
        user.setRole(role);
        return userRepository.save(user); // Hibernate inserts into DB
    }
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

}
