package com.example.todo_app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class UserService {

    @Bean
    public UserDetailsService userDetailsService() {
        var user = User.builder()
            .username("admin")
            .password("{noop}password")  // {noop} for plain text in dev (use BCrypt in prod)
            .roles("USER")
            .build();
        return new InMemoryUserDetailsManager(user);
    }
}