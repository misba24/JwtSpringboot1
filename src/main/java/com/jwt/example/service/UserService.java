package com.jwt.example.service;

import com.jwt.example.models.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class UserService {
    private List<User> store = new ArrayList<>();

    public UserService() {
        store.add(new User(UUID.randomUUID().toString(), "Misba", "misba@gmail.com"));
        store.add(new User(UUID.randomUUID().toString(), "Sana", "sana@gmail.com"));
        store.add(new User(UUID.randomUUID().toString(), "raj", "raj@gmail.com"));
        store.add(new User(UUID.randomUUID().toString(), "Mahesh", "mahesh@gmail.com"));
    }
    public List<User> getUsers() {
        return this.store;
    }
}
