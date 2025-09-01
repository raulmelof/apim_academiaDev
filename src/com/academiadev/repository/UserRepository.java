package com.academiadev.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.academiadev.model.Users;

public class UserRepository {

    private final Map<String, Users> database = new HashMap<>();

    public void save(Users user) {
        database.put(user.getEmail(), user);
    }

    public Optional<Users> findByEmail(String email) {
        return Optional.ofNullable(database.get(email));
    }

    public List<Users> findAll() {
        return new ArrayList<>(database.values());
    }
}