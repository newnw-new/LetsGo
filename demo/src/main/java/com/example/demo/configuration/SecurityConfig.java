package com.example.demo.configuration;


import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> {
                    auth.requestMatchers(HttpMethod.POST, "LetsGo/register").permitAll()
                            .requestMatchers("/swagger-ui/**",
                             "/v3/api-docs/**",
                             "/swagger-resources/**",
                             "/webjars/**",
                             "/configuration/ui",
                             "/configuration/security").permitAll()
                            .requestMatchers("LetsGo/admin/**").hasRole("ADMIN")
                            .requestMatchers("LetsGo/**").hasRole("USER")
                            .anyRequest().denyAll();
                })
                .httpBasic(Customizer.withDefaults()).build();
    }

    @Bean
    public UserDetailsService userDetailsService(UserService userService){
        return username -> {
          User user = userService.getUserByUserUsername(username);
          return org.springframework.security.core.userdetails.User.builder()
                  .username(Long.toString(user.getId()))
                  .password((user.getPassword()))
                  .roles(user.getRole().getRoleString())
                  .build();
        };
    }
}
