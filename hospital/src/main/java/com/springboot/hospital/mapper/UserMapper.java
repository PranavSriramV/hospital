package com.springboot.hospital.mapper;

import com.springboot.hospital.enums.Role;
import com.springboot.hospital.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public static User convertDtoToEntity(String username, String email, String password, Role role) {
        User user = new User(); // this user has no id
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole(role);
        return user;
    }
}
