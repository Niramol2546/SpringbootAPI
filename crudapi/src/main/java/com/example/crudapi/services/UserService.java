package com.example.crudapi.services;
import com.example.crudapi.entity.User;

import java.util.List;

public interface UserService {
    User save(User user);
    List<User>findAll();

    User findById(int id);
}
