package com.project.evidenceapp.service.impl;

import com.project.evidenceapp.entity.User;
import com.project.evidenceapp.service.UserService;
import com.project.evidenceapp.repository.UserRepository;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder; 

    
    @Override
    public User creatUser(User user) {
        if(userRepository.existsByUserId(user.getUserId())) {
            throw new IllegalArgumentException("Email already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Integer userId) {
        getUserById(userId);
        userRepository.deleteById(userId);
        
    }

    @Override
    public boolean existByUserId(Integer userId) {
        return userRepository.existsByUserId(userId);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Integer userId) {
        return userRepository.findById(userId).orElseThrow(() -> new EntityNotFoundException("User not found with ID: " + userId));
    }

    @Override
    public User login(String badgeNumber, String password) {
        User user = userRepository.findByBadgeNumber(badgeNumber)
                .orElseThrow(() -> new EntityNotFoundException("User not found with badge number: " + badgeNumber));

        if (passwordEncoder.matches(password, user.getPassword())) {
            return user;
        } else {
            throw new IllegalArgumentException("Invalid password");
        }
    }

    @Override
    public User updateUser(Integer userId, User user) {
        User existingUser = getUserById(userId);
        existingUser.setName(user.getName());
        existingUser.setBadgeNumber(user.getBadgeNumber());
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        existingUser.setRole(user.getRole());
        return userRepository.save(existingUser);
    }

}
