package com.user.service;

import com.user.model.User;
import com.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> getAll() {
        return repository.findAll();
    }

    public Optional<User> getById(Long id) {
        return repository.findById(id);
    }

    public User save(User obj) {
        return repository.save(obj);
    }

    public Optional<User> update(Long id, User newObj) {
        return repository.findById(id).map(obj -> {
            obj.setName(newObj.getName());obj.setEmail(newObj.getEmail());
            return repository.save(obj);
        });
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
