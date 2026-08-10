package com.springboot.hospital.config;

import com.springboot.hospital.service.MyUserSecurityService;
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
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        // Auth API
                        .requestMatchers("/api/auth/login").authenticated()
                        .requestMatchers("/api/auth/user-details").authenticated()

                        .requestMatchers(HttpMethod.POST, "/api/auth/add/admin").permitAll()

                        // Sign Up / Insert user APIs
                        .requestMatchers(HttpMethod.POST, "/api/patient/add").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/doctor/add/{departmentId}").hasAnyAuthority("ADMIN")

                        // Department API
                        .requestMatchers(HttpMethod.GET, "/api/patient/get-all").permitAll()
                        .requestMatchers(HttpMethod.GET, "api/prescription/by-consultation/{consultationId}").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/test-report/by-consultation/{consultationId}").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/consultation/by-appointment/{appointmentId}").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/payment/by-appointment/{appointmentId}").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/department/get-all").permitAll()

                        .requestMatchers(HttpMethod.POST, "/api/department/add").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/api/department/delete/{id}").permitAll()

                        // Doctor listing is open, doctor management is admin only
                        .requestMatchers("/api/doctor/image/upload/{doctorId}").hasAnyAuthority("SELLER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/doctor/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/consultation/add/{appointmentId}").permitAll()
                        .requestMatchers("/api/doctor/de-activate").hasAnyAuthority("DOCTOR", "ADMIN")

                        // Appointment booking is for logged-in patients
                        .requestMatchers("/api/appointment/book/**").hasAnyAuthority("PATIENT", "ADMIN")
                        .requestMatchers("/api/appointment/doctor-schedule").hasAuthority("DOCTOR")

                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    @Bean
    public PasswordEncoder getEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authProvider() {
        DaoAuthenticationProvider dao = new DaoAuthenticationProvider(myUserSecurityService);
        dao.setPasswordEncoder(getEncoder());
        return dao;
    }
}
