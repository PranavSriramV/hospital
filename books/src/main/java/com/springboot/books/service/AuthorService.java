package com.springboot.books.service;

import com.springboot.books.dto.request.AuthorReqDto;
import com.springboot.books.enums.Role;
import com.springboot.books.mapper.AuthorMapper;
import com.springboot.books.mapper.UserMapper;
import com.springboot.books.model.Author;
import com.springboot.books.model.User;
import com.springboot.books.repository.AuthorRepository;
import com.springboot.books.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void insert(AuthorReqDto authorReqDto) {
        // Step 1: Fetch User details from dto
        User user = UserMapper.convertDtoToEntity(authorReqDto.username(),
                authorReqDto.password(),
                Role.AUTHOR);

        // encode the password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // save user in db
        user = userRepository.save(user); // this user has an id

        // Step 2: Convert dto to Author entity
        Author author = AuthorMapper.convertDtoToEntity(authorReqDto);

        // Step 3: Attach user to author
        author.setUser(user);

        // Step 4: Save author in Db
        authorRepository.save(author);
    }
}
