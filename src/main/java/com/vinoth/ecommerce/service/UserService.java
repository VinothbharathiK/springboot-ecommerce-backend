package com.vinoth.ecommerce.service;

import com.vinoth.ecommerce.entity.User;
import com.vinoth.ecommerce.exception.UserNotFoundException;
import com.vinoth.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User registerUser(User user){
        if(userRepository.existsByEmail(user.getEmail())){
            throw new RuntimeException("User already exist, try to login");
        }

        return userRepository.save(user);
    }

    public User updateUser( Long userID, User updateUser){
        User user=userRepository.findById(userID).orElseThrow(()-> new UserNotFoundException(userID));
        user.setName(updateUser.getName());
        user.setEmail(updateUser.getEmail());
        user.setPassword(updateUser.getPassword());

        return userRepository.save(user);
    }

    public void deleteUser(Long userId){
        userRepository.deleteById(userId);
    }

    public User getUserDetails(Long userId){
        return userRepository.findById(userId).orElseThrow(()-> new UserNotFoundException(userId));

    }


}
