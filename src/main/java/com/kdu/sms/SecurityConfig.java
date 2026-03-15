package com.kdu.sms;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // ─── Admin Credentials ────────────────────────────────────────────────────
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "kdu@2026";

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // Allow login page and static resources without login
                        .requestMatchers("/login", "/css/**", "/js/**", "/images/**").permitAll()
                        // Everything else requires login
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")          // Our custom login page
                        .defaultSuccessUrl("/", true) // Go to dashboard after login
                        .failureUrl("/login?error")   // Go back to login if wrong password
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout") // Go to login after logout
                        .permitAll()
                );

        return http.build();
    }

    // ─── Admin User Setup ─────────────────────────────────────────────────────
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.builder()
                .username(ADMIN_USERNAME)
                .password(passwordEncoder().encode(ADMIN_PASSWORD))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(admin);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}