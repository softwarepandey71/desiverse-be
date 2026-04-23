package com.ecommerce.desiverse.config;

import com.ecommerce.desiverse.security.JwtFilter;
import com.ecommerce.desiverse.service.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtFilter jwtFilter;
    private final CustomUserDetailsService customUserDetailsService;

    // ✅ ADD THIS (missing tha)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ✅ AuthenticationManager
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .userDetailsService(customUserDetailsService)

                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers("/auth/**").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        // GET products → sab dekh sakte
                        .requestMatchers(HttpMethod.GET, "/products/**")
                        .hasAnyRole("USER","VENDOR","ADMIN")

                        // POST product → sirf vendor/admin
                        .requestMatchers(HttpMethod.POST, "/products")
                        .hasAnyRole("VENDOR","ADMIN")

                        // approve → admin only
                        .requestMatchers("/products/approve/**")
                        .hasRole("ADMIN")
                        .requestMatchers("/orders/**").hasAnyRole("USER","ADMIN")

                        .requestMatchers("/api/wishlist/**").permitAll() // ✅ allow wishlist
                        .requestMatchers("/api/**").permitAll()

                        .anyRequest().authenticated()
                )

                // 🔥 ADD JWT FILTER
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .cors(cors -> {});

        return http.build();
    }
}