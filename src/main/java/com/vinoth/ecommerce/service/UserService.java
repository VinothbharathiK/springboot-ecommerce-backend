package com.vinoth.ecommerce.service;

import com.vinoth.ecommerce.entity.User;

public interface UserService {

    User registerUser(User user);

    User updateUser(Long userID, User updateUser);

    void deleteUser(Long userId);

    User getUserDetails(Long userId);
}
