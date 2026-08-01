package com.vinoth.ecommerce.service.impl;

import com.vinoth.ecommerce.entity.User;
import com.vinoth.ecommerce.exception.UserNotFoundException;
import com.vinoth.ecommerce.repository.UserRepository;
import com.vinoth.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User registerUser(User user){
        if(userRepository.existsByEmail(user.getEmail())){
            log.warn("Registration failed. Email already exists: {}", user.getEmail());
            throw new RuntimeException("User already exist, try to login");
        }
        log.info("User registering: {}", user.getEmail());
        User userSaved=userRepository.save(user);
        log.info("User registered: {}", userSaved.getEmail());

        return userSaved;

    }

    @Override
    public User updateUser( Long userID, User updateUser){
        log.info("Updating user: {}", userID);
        User user=userRepository.findById(userID).orElseThrow(()-> new UserNotFoundException(userID));
        user.setName(updateUser.getName());
        user.setEmail(updateUser.getEmail());
        user.setPassword(updateUser.getPassword());
        log.info("User updated: {}", user.getEmail());

        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long userId){
        log.info("Deleting user: {}", userId);
        userRepository.deleteById(userId);
    }

    @Override
    public User getUserDetails(Long userId){
        log.info("Fetching user details: {}", userId);
        User user = userRepository.findById(userId).orElseThrow(()-> new UserNotFoundException(userId));
        log.info("User details fetched: {}", user.getEmail());
        return user;
    }
}
