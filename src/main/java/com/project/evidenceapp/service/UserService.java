package com.project.evidenceapp.service;

import com.project.evidenceapp.entity.User;

import java.util.List;

public interface UserService {


    User creatUser(User user);
    User getUserById(Integer userId);
    List<User> getAllUsers();
    User updateUser(Integer userId, User user);
    void deleteUser(Integer userId);
    User login(String name, String password);
    boolean existByUserId(Integer userId);

}
