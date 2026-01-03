package com.krish.spring_form_login.config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfiguration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Component;

@Component
public class SpringSecurityConfig {
    /**
     * Defines an in-memory user details service.
     *
     * @return the UserDetailsService bean.
     */
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {


        // Define a user with username 'user', password 'password', and role 'USER'
        var user = User.withUsername("krish")
                .password(passwordEncoder.encode("krish")) // {noop} indicates that no password encoder is used
                .roles("USER")
                .build();

        // Define a user with username 'user', password 'password', and role 'USER'
        var admin = User.withUsername("admin")
                .password(passwordEncoder.encode("admin")) // {noop} indicates that no password encoder is used
                .roles("ADMIN")
                .build();

        // Create an in-memory user details manager
        // Return the configured UserDetailsService bean
        return new InMemoryUserDetailsManager(user,admin);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/app/**").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(Customizer.withDefaults())
                .logout(Customizer.withDefaults());

        return http.build();
    }
}
