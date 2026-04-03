package com.zorvyn.finance.service;

import com.zorvyn.finance.entity.User;
import com.zorvyn.finance.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User create(User user) {
        return repo.save(user);
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public User updateStatus(Long id, boolean active) {
        User u = repo.findById(id).orElseThrow();
        u.setActive(active);
        return repo.save(u);
    }
}