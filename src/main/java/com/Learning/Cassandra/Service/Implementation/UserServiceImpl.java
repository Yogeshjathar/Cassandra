package com.Learning.Cassandra.Service.Implementation;

import com.Learning.Cassandra.Entity.User;
import com.Learning.Cassandra.Repository.UserRepository;
import com.Learning.Cassandra.Service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repo;

    public UserServiceImpl(UserRepository repo){
        this.repo = repo;
    }

    @Override
    public User getUserById(UUID id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    @Override
    public User createUser(User user) {
        if (user.getId() == null) user.setId(UUID.randomUUID());
        return repo.save(user);
    }

    @Override
    public User updateUser(UUID id, User updatedUser) {
        return repo.findById(id)
                .map(existingUser -> {
                    existingUser.setName(updatedUser.getName());
                    existingUser.setEmail(updatedUser.getEmail());
                    return repo.save(existingUser);
                })
                .orElse(null);
    }

    @Override
    public void deleteUser(UUID id) {
        repo.deleteById(id);
    }
}
