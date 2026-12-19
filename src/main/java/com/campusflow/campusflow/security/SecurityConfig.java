
package com.campusflow.campusflow.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(
                List.of("http://localhost:5173")
        );

        configuration.setAllowedMethods(
                List.of("GET", "POST", "PUT", "DELETE", "OPTIONS")
        );

        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", configuration);

        return source;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .cors(cors ->
                        cors.configurationSource(corsConfigurationSource())
                )
                .csrf(csrf -> csrf.disable())
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                .authorizeHttpRequests(auth -> auth

                        // Swagger
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**"
                        ).permitAll()

                        // Authentication
                        .requestMatchers("/api/auth/**").permitAll()

                        // CORS
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // Student profile
                        .requestMatchers(HttpMethod.GET, "/api/students/me")
                        .hasAnyRole("ADMIN", "STUDENT")

                        // Other student records - ADMIN only
                        .requestMatchers(HttpMethod.GET, "/api/students/**")
                        .hasRole("ADMIN")

                        // Student write operations - ADMIN only
                        .requestMatchers(HttpMethod.POST, "/api/students/**")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.PUT, "/api/students/**")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/api/students/**")
                        .hasRole("ADMIN")

                        // Own attendance - ADMIN and STUDENT
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/attendance/me",
                                "/api/attendance/me/**"
                        ).hasAnyRole("ADMIN", "STUDENT")

                        // Other attendance records - ADMIN only
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/attendance/student/**"
                        ).hasRole("ADMIN")

                        // Attendance write - ADMIN only
                        .requestMatchers(HttpMethod.POST, "/api/attendance/**")
                        .hasRole("ADMIN")

                        // Own marks - ADMIN and STUDENT
                        .requestMatchers(HttpMethod.GET, "/api/marks/me")
                        .hasAnyRole("ADMIN", "STUDENT")

                        // Other marks records - ADMIN only
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/marks/student/**"
                        ).hasRole("ADMIN")

                        // Marks write - ADMIN only
                        .requestMatchers(HttpMethod.POST, "/api/marks/**")
                        .hasRole("ADMIN")

                        // Admin endpoints
                        .requestMatchers("/api/admin/**")
                        .hasRole("ADMIN")

                        // All remaining requests require authentication
                        .anyRequest().authenticated()
                )

                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
