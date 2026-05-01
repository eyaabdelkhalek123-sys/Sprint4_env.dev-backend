package com.eya.films.security;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.security.config.Customizer;

import java.util.Collections;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	KeycloakRoleConverter keycloakRoleConverter;
	

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(request -> {
                    CorsConfiguration config = new CorsConfiguration();
                    config.setAllowedOrigins(Collections.singletonList("http://localhost:4200"));
                    config.setAllowedMethods(Collections.singletonList("*"));
                    config.setAllowedHeaders(Collections.singletonList("*"));
                    config.setExposedHeaders(Collections.singletonList("Authorization"));
                    config.setAllowCredentials(true);
                    return config;
                }))
                .authorizeHttpRequests(requests -> requests
                		.requestMatchers("/api/**").permitAll()
                		.requestMatchers("/api/all/**").hasAnyAuthority("ADMIN", "USER")
                        .requestMatchers(HttpMethod.GET, "/api/getbyid/**").hasAnyAuthority("ADMIN", "USER")
                        .requestMatchers(HttpMethod.POST, "/api/addfil/**").hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/updatefil/**").hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/delfil/**").hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/image/upload").hasAnyAuthority("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/image/uplaodImageFilm/**").hasAuthority("ADMIN") 
                        .requestMatchers(HttpMethod.DELETE, "/api/image/delete/**").hasAuthority("ADMIN")       
                        .requestMatchers(HttpMethod.GET, "/api/image/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/image/**").permitAll()
                        .anyRequest().authenticated())
                		
                //.oauth2ResourceServer(rs -> rs.jwt(Customizer.withDefaults()));
                .oauth2ResourceServer(ors->ors.jwt(jwt-> 
                jwt.jwtAuthenticationConverter(keycloakRoleConverter)));
        return http.build();
    }
}