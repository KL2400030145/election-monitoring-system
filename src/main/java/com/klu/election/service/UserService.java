package com.klu.election.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.election.entity.User;
import com.klu.election.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // register user
    public User register(User user) {
        return userRepository.save(user);
    }

    // login user
    public User login(String email, String password) {
        User u = userRepository.findByEmail(email);
        if (u != null && u.getPassword().equals(password)) {
            return u;
        }
        return null;
    }
}