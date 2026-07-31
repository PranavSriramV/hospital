package com.springboot.hospital.controller;

import com.springboot.hospital.dto.request.AdminDto;
import com.springboot.hospital.dto.response.TokenDto;
import com.springboot.hospital.dto.response.UserRespDto;
import com.springboot.hospital.model.User;
import com.springboot.hospital.service.UserService;
import com.springboot.hospital.utility.JwtUtility;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final UserService userService;
    private final JwtUtility jwtUtility;
    private Logger logger =  LoggerFactory.getLogger("AuthController.class");


    @PostMapping("/add/admin")
    public void addAdmin(@RequestBody AdminDto adminDto) {
        userService.addAdmin(adminDto);
    }

    // Before the user hits this /login api here in controller, spring would have already checked credentials
    @GetMapping("/login")
    public TokenDto login(Principal principal) {
        String loggedInUsername = principal.getName();
        // Generate the token for this username
        String token = jwtUtility.generateToken(loggedInUsername);

        // fetch user details to pass the role
        User user = userService.getUserDetails(loggedInUsername);

        return new TokenDto(
                token,
                jwtUtility.extractExpiration(token).toString(),
                user.getRole().toString()
        );
    }
    @GetMapping("/user-details")
    public UserRespDto getUserDetails(Principal principal){
        logger.info("Fetching details of User {}", principal.getName());
        String loggedInUsername = principal.getName();
        User user =  userService.getUserDetails(loggedInUsername);
        return new UserRespDto(
                loggedInUsername,
                user.getRole().toString()
        );
    }
}
