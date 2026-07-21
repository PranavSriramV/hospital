package com.springboot.books.config;

import com.springboot.books.service.MyUserSecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final MyUserSecurityService myUserSecurityService;
    private final JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securedFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(authorize -> authorize
                        // Auth API
                        .requestMatchers("/api/auth/login").authenticated()
                        // Sign Up Insert user APIs
                        .requestMatchers(HttpMethod.POST, "/api/auth/add/admin").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/author/add").hasAuthority("ADMIN")

                        // Book Read APIs - only an AUTHOR can manage their own books
                        .requestMatchers(HttpMethod.GET, "/api/book/get-all").hasAnyAuthority("AUTHOR")
                        .requestMatchers(HttpMethod.GET, "/api/book/get-one/{isbn}").hasAnyAuthority("AUTHOR")

                        // Book Write APIs - only an AUTHOR can manage their own books
                        .requestMatchers(HttpMethod.POST, "/api/book/add").hasAuthority("AUTHOR")
                        .requestMatchers(HttpMethod.DELETE, "/api/book/delete/{isbn}").hasAuthority("AUTHOR")

                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }
    @Bean
    public PasswordEncoder getEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authProvider() {
        DaoAuthenticationProvider dao = new DaoAuthenticationProvider(myUserSecurityService);
        dao.setPasswordEncoder(getEncoder());
        return dao;
    }
}
