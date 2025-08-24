package com.example.eCommerceSite.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import com.example.eCommerceSite.service.CustomUserDetailsService;
import com.example.eCommerceSite.repository.UserRepo;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    @Autowired
    private UserRepo userRepo;

    @Bean
    public UserDetailsService userDetailsService() {
        return new CustomUserDetailsService(userRepo);
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, JwtAuthenticationFilter jwtAuthenticationFilter) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                // Swagger and API docs
                .requestMatchers(
                    "/v3/api-docs/**",
                    "/swagger-ui.html",
                    "/swagger-ui/**"
                ).permitAll()
                
                // Authentication endpoints
                .requestMatchers("/auth/**").permitAll()
                
                // Test endpoints
                .requestMatchers("/test/**").permitAll()
                
                // Admin only endpoints - User management
                .requestMatchers("/api/users/**").hasRole("ADMIN")
                
                // Product management - Admin and Manager can CRUD
                .requestMatchers(org.springframework.http.HttpMethod.POST, "/api/products/**").hasAnyRole("ADMIN", "MANAGER")
                .requestMatchers(org.springframework.http.HttpMethod.PUT, "/api/products/**").hasAnyRole("ADMIN", "MANAGER")
                .requestMatchers(org.springframework.http.HttpMethod.DELETE, "/api/products/**").hasAnyRole("ADMIN", "MANAGER")
                
                // Product viewing - All authenticated users
                .requestMatchers(org.springframework.http.HttpMethod.GET, "/api/products/**").hasAnyRole("ADMIN", "MANAGER", "USER")
                .requestMatchers("/api/products/filter/**").hasAnyRole("ADMIN", "MANAGER", "USER")
                
                // Order management - Admin can view all, Manager can view/update, User can create/view own
                .requestMatchers(org.springframework.http.HttpMethod.GET, "/api/orders/**").hasAnyRole("ADMIN", "MANAGER", "USER")
                .requestMatchers(org.springframework.http.HttpMethod.POST, "/api/orders/**").hasAnyRole("ADMIN", "MANAGER", "USER")
                .requestMatchers(org.springframework.http.HttpMethod.PUT, "/api/orders/**").hasAnyRole("ADMIN", "MANAGER")
                .requestMatchers(org.springframework.http.HttpMethod.DELETE, "/api/orders/**").hasRole("ADMIN")
                
                // Order items - All authenticated users
                .requestMatchers("/api/order-items/**").hasAnyRole("ADMIN", "MANAGER", "USER")
                
                // Everything else requires authentication
                .anyRequest().authenticated()
            )
            .userDetailsService(userDetailsService())
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
