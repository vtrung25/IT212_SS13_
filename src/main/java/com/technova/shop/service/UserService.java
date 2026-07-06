package com.technova.shop.service;

import com.technova.shop.dto.RegisterRequest;
import com.technova.shop.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import java.util.List;

public interface UserService extends UserDetailsService {
    User register(RegisterRequest request);
    User findByUsername(String username);
    List<User> getAllUsers();
    User updateUserRole(Long userId, String roleName);
}

