package com.delivery.config;

import com.delivery.security.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable()
                .cors().disable()
                .authorizeRequests()
                .antMatchers("/", "/login", "/client/**", "/staff/**", "/director/**").permitAll()
                .antMatchers("/css/**", "/js/**", "/images/**", "/webjars/**").permitAll()

                .antMatchers("/api/auth/login", "/api/auth/register").permitAll()

                .antMatchers(HttpMethod.GET, "/api/client/**").hasAnyAuthority("ROLE_CLIENT", "ROLE_DIRECTOR")
                .antMatchers(HttpMethod.POST, "/api/client/**").hasAuthority("ROLE_CLIENT")
                .antMatchers("/api/staff/**").hasAnyAuthority("ROLE_STAFF", "ROLE_DIRECTOR")
                .antMatchers("/api/director/**").hasAuthority("ROLE_DIRECTOR")
                .antMatchers("/api/orders/**").hasAuthority("ROLE_DIRECTOR")

                .anyRequest().authenticated()
                .and()
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}