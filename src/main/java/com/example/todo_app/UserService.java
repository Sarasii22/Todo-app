package com.example.todo_app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;  // Use @Configuration for beans (better than @Service here)
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration  // Changed from @Service: Standard for config/beans
public class UserService {

    @Bean
    public UserDetailsService userDetailsService() {
        var user = User.withDefaultPasswordEncoder()
            .username("admin")
            .password("password")
            .roles("USER")
            .build();
        return new InMemoryUserDetailsManager(user);
    }
}