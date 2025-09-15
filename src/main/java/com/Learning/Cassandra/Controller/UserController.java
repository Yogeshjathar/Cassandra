package com.Learning.Cassandra.Controller;

import java.util.UUID;

import com.Learning.Cassandra.Entity.User;
import com.Learning.Cassandra.Repository.UserRepository;
import com.Learning.Cassandra.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;


    @Autowired
    public UserController(UserService service) {
        this.service =  service;
    }


    @GetMapping
    public Iterable<User> getAllUser() {
        return service.getAllUsers();
    }


    @PostMapping
    public User createUser(@RequestBody User user) {
        return service.createUser(user);
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable UUID id) {
        return service.getUserById(id);
    }

    @PutMapping("/{id}")
    public User update(@PathVariable UUID id, @RequestBody User updatedUser) {
        return service.updateUser(id,updatedUser);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable UUID id) {
        service.deleteUser(id);
    }
}
