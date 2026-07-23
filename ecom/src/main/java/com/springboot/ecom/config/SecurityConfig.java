package com.springboot.ecom.config;

import com.springboot.ecom.service.MyUserSecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

//    @Bean
//    public UserDetailsService users() {
//        UserDetails customer1 = User.builder()
//                .username("customer1")
//                .password("{noop}customer1")
//                .roles("CUSTOMER")
//                .build();
//        UserDetails customer2 = User.builder()
//                .username("customer2")
//                .password("{noop}customer2")
//                .roles("CUSTOMER")
//                .build();
//        UserDetails executive1 = User.builder()
//                .username("executive1")
//                .password("{noop}executive1")
//                .authorities("EXECUTIVE")
//                .build();
//        UserDetails seller1 = User.builder()
//                .username("seller1")
//                .password("{noop}seller1")
//                .authorities("SELLER")
//                .build();
//
//        return new InMemoryUserDetailsManager(customer1, customer2, executive1, seller1);
//    }
    private final MyUserSecurityService myUserSecurityService;
    private final JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securedFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/api/product/by-category/{categoryId}").permitAll()
                        .requestMatchers("/api/product/count/for-each-seller").hasAuthority("EXECUTIVE")
                        .requestMatchers("/api/product/purchase/by-customer").hasAnyAuthority("EXECUTIVE", "CUSTOMER")
                                // Auth API
                          .requestMatchers("/api/auth/login").authenticated()
                        // Sign Up Insert user APIs
                        .requestMatchers(HttpMethod.POST, "/api/auth/add/admin").permitAll()

                        .requestMatchers(HttpMethod.POST,"/api/executive/add").hasAnyAuthority("ADMIN")
                        .requestMatchers(HttpMethod.POST,"/api/customer/add").permitAll()
                        .requestMatchers(HttpMethod.POST,"/api/seller/add").hasAnyAuthority("ADMIN", "EXECUTIVE")
                                // Seller API
                        .requestMatchers("/api/seller/de-activate").hasAnyAuthority("SELLER", "ADMIN")

                                // Executive API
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
