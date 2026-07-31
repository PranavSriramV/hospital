package com.springboot.hospital.service;

import com.springboot.hospital.dto.request.AdminDto;
import com.springboot.hospital.enums.Role;
import com.springboot.hospital.exception.InvalidCredentialsException;
import com.springboot.hospital.model.User;
import com.springboot.hospital.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void addAdmin(AdminDto adminDto) {
        // Prepare the user
        User user = new User();
        user.setUsername(adminDto.username());
        user.setEmail(adminDto.email());
        user.setPassword(passwordEncoder.encode(adminDto.password()));
        user.setRole(Role.ADMIN);
        user.setActivated(true);
        user.setVerified(true);

        // save user in DB
        userRepository.save(user);
    }

    public User getUserDetails(String loggedInUsername) {
        return userRepository.loadUserByUsername(loggedInUsername)
                .orElseThrow(() -> new InvalidCredentialsException("Login Denied"));
    }
}
