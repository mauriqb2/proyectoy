package com.catolica.proyectoy.service;

import com.catolica.proyectoy.entity.User;
import com.catolica.proyectoy.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users;
    }

    public User getUserByCI(int ci) {
        User user = userRepository.findById(ci).orElse(null);
        return user;
    }

    public User createUser(User user) {
        return this.userRepository.save(user);
    }

    public User updateUser(int ci, User user) {
        User userToUpdate = userRepository.findById(ci).orElse(null);
        userToUpdate.setName(user.getName());
        userToUpdate.setLastname(user.getLastname());
        userToUpdate.setAge(user.getAge());
        return userRepository.save(user);
    }

    public void deleteUser(int ci) {
        User user = userRepository.findById(ci).orElse(null);
        userRepository.delete(user);
    }
}
