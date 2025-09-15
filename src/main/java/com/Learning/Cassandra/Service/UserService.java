package com.Learning.Cassandra.Service;

import com.Learning.Cassandra.Entity.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public interface UserService{

    public User getUserById(UUID id);

    public List<User> getAllUsers();

    public User createUser(User user);

    public User updateUser(UUID id, User user);

    public void deleteUser(UUID id);
}
