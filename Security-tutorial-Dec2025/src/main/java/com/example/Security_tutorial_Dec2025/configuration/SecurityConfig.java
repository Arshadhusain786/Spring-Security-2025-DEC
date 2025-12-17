package com.example.Security_tutorial_Dec2025.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig
{
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception
    {

                // Disable CSRF (ok for learning / Postman / APIs)
        httpSecurity
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login", "/signup", "/home").permitAll()
                        .requestMatchers("/student").hasRole("STUDENT")
                        .requestMatchers("/admin").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )

                .httpBasic(Customizer.withDefaults())

                .logout(logout -> logout.permitAll());
        return httpSecurity.build();
    }
    @Bean
    public UserDetailsService userDetailsService()
    {
        //without database
//        UserDetails user1 = User.builder()
//                .username("Arshad")
//                .password(passwordEncoder().encode("Arshad123"))
//                .roles("STUDENT")
//                .build();
//        UserDetails user2 = User.builder()
//                .username("Akash")
//                .password(passwordEncoder().encode("Akash123"))
//                .roles("ADMIN")
//                .build();
//        UserDetails user3 = User.builder()
//                .username("Sharad")
//                .password(passwordEncoder().encode("Sharad123"))
//                .roles("STUDENT")
//                .build();
        return  new CustomUserDetailService();
    }
    @Bean
    public AuthenticationProvider authenticationProvider()
    {
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(userDetailsService());
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());

        return  daoAuthenticationProvider;
    }
    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }

}
