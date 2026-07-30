package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.entity.User;
import com.vinoth.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user){
        User savedUser=userService.registerUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    @PutMapping("/profile/{userId}")
    public ResponseEntity<User> updateUser(@PathVariable Long userId, @RequestBody User updateUser){
        User updatedUser=userService.updateUser(userId, updateUser);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/profile/{userId}")
    public String deleteUser(@PathVariable Long userId){
        userService.deleteUser(userId);
        return "User deleted successfully";

    }

    @GetMapping("/profile/{userId}")
    public ResponseEntity<User> getUserDetails(@PathVariable Long userId){
        User user=userService.getUserDetails(userId);
        return ResponseEntity.ok(user);
    }
}
