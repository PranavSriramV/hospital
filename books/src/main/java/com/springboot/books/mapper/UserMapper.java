package com.springboot.books.mapper;

import com.springboot.books.enums.Role;
import com.springboot.books.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public static User convertDtoToEntity(String username, String password, Role role){
        User user = new User(); // this user has no id
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);
        return user;
    }
}
