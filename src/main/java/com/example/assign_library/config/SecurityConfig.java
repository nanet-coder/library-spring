package com.example.assign_library.config;

import com.example.assign_library.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // Required for @PreAuthorize in the Controller
public class SecurityConfig {

    private final CustomUserDetailsService customUserDetailsService;

    public SecurityConfig(CustomUserDetailsService customUserDetailsService) {
        this.customUserDetailsService = customUserDetailsService;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder authBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);

        // Configure Admin and Database sources
        authBuilder.inMemoryAuthentication()
                .withUser("admin").password(passwordEncoder().encode("admin123")).roles("LIBRARIAN");
        authBuilder.userDetailsService(customUserDetailsService).passwordEncoder(passwordEncoder());

        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/register/**", "/login/**", "/css/**", "/js/**").permitAll()
                        .requestMatchers("/loans/new/**", "/loans/save/**", "/loans/return/**").hasRole("LIBRARIAN")
                        .requestMatchers("/loans/**").hasAnyRole("USER", "LIBRARIAN")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/dashboard", true)
                        .failureUrl("/login?error=true").permitAll()
                )
                .logout(logout -> logout
                        .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                        .logoutSuccessUrl("/login?logout").permitAll()
                )
                // Redirects the 403 Forbidden error to a cleaner view (optional)
                .exceptionHandling(ex -> ex.accessDeniedPage("/books?denied"));

        return http.build();
    }
}