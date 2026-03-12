package com.example.crudapi.services;

import com.example.crudapi.entity.User;
import com.example.crudapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceAction implements UserService{

    private UserRepository userRepository;

    @Autowired
    public UserServiceAction(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User findById(int id) {
        return null;
    }

    public User findByID(Integer id){
        Optional<User> result = userRepository.findById(id);
        User data=null;
        if (result.isPresent()){
            data=result.get();
        }else {
            throw new RuntimeException("ไม่พบข้อมูลผู้ใช้"+id);
        }
        return data;
    }
}
