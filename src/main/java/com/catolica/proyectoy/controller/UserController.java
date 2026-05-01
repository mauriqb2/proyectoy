package com.catolica.proyectoy.controller;

import com.catolica.proyectoy.entity.User;
import com.catolica.proyectoy.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return this.userService.getAllUsers();
    }

    @GetMapping("/{ci}")
    public User getUserByCI(@PathVariable int ci) {
        return this.userService.getUserByCI(ci);
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return this.userService.createUser(user);
    }

    @PutMapping("/{ci}")
    public User updateUser(@PathVariable int ci, @RequestBody User user) {
        return userService.updateUser(ci, user);
    }

    @DeleteMapping("/{ci}")
    public void deleteUser(@PathVariable int ci) {
        this.userService.deleteUser(ci);
    }

}
