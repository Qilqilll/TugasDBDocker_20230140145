package com.praktikum7.praktikum7.service;

import com.praktikum7.praktikum7.model.User;
import com.praktikum7.praktikum7.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository UserRepository;

    public UserService(UserRepository UserRepository) {
        this.UserRepository = UserRepository;
    }

    public User addUser(User request){
        request.setId(UUID.randomUUID().toString());
        return  UserRepository.save(request);
    }

    public List<User> getALLusers(){
        return UserRepository.findAll();
    }

    public User getUserByid(String id){
        return UserRepository.findById(id).orElse(null);
    }

    public User updateUser(String id, User request) {
        User existingUser = UserRepository.findById(id).orElse(null);
        if (existingUser != null) {
            existingUser.setName(request.getName());
            existingUser.setNim(request.getNim());
            return UserRepository.save(existingUser);
        }
        return null;
    }

    public void deleteUser(String id)
    {
        UserRepository.deleteById(id);
    }



}
