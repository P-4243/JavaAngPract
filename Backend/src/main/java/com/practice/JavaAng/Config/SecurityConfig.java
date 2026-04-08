package com.practice.JavaAng.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Disabled for local development/testing
                .cors(Customizer.withDefaults()) // Links to the WebConfig we wrote earlier!
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/products/active").permitAll() // Public: Anyone can see deals
                        .requestMatchers(HttpMethod.POST, "/api/v1/products/**").hasRole("ADMIN") // Secure: Only Admin adds products
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults()); // Syllabus: Basic Security

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        // In IT production, this would be a Database lookup. For HU learning, we use In-Memory.
        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("hashedin_admin")
                .password("deloitte2026")
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(admin);
    }
}
