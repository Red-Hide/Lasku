package com.redhide.webtest.service;

import com.redhide.webtest.exceptions.ResourceNotFoundException;
import com.redhide.webtest.models.User;
import com.redhide.webtest.repository.UserRepository;
import jakarta.annotation.Nullable;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User add(String name){
        final User user = new User(name);
        userRepository.save(user);
        return user;
    }

    public void delete(Long id){
        if(userRepository.existsById(id)) {
            userRepository.deleteById(id);
        }else{
            throw new ResourceNotFoundException("User not found with id: " + id);
        }
    }

    @Nullable
    public User findById(Long id){
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
    }

    public User getReferenceById(Long id){
        return userRepository.getReferenceById(id);
    }
}
