
package com.hirehub.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        return http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                		.requestMatchers("/swagger-ui/**","/swagger-ui.html","/v3/api-docs","/v3/api-docs/**").permitAll()
                        .requestMatchers("/error").permitAll()

                        .requestMatchers(HttpMethod.POST, "/api/users").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()

                        .requestMatchers("/api/candidates/**")
                        .hasAnyRole("CANDIDATE", "ADMIN")

                        .requestMatchers("/api/applications/candidate/**")
                        .hasAnyRole("CANDIDATE", "ADMIN")

                        .requestMatchers(HttpMethod.POST, "/api/jobs/**")
                        .hasAnyRole("ADMIN", "RECRUITER")

                        .requestMatchers(HttpMethod.PUT, "/api/jobs/**")
                        .hasAnyRole("ADMIN", "RECRUITER")

                        .requestMatchers(HttpMethod.PATCH, "/api/jobs/**")
                        .hasAnyRole("ADMIN", "RECRUITER")

                        .requestMatchers("/api/recruiters/**")
                        .hasAnyRole("ADMIN", "RECRUITER")

                        .requestMatchers("/api/applications/job/**")
                        .hasAnyRole("RECRUITER", "ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/jobs/**")
                        .permitAll()

                        .requestMatchers("/api/companies/**")
                        .hasRole("ADMIN")

                        .anyRequest().authenticated()
                )

                // Connect JWT authentication and role conversion
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt
                                .jwtAuthenticationConverter(
                                        jwtAuthenticationConverter()
                                )
                        )
                )

                .build();
    }

    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {

        JwtGrantedAuthoritiesConverter authoritiesConverter =
                new JwtGrantedAuthoritiesConverter();

        authoritiesConverter.setAuthoritiesClaimName("role");
        authoritiesConverter.setAuthorityPrefix("ROLE_");

        JwtAuthenticationConverter converter =
                new JwtAuthenticationConverter();

        converter.setJwtGrantedAuthoritiesConverter(authoritiesConverter);

        return converter;
    }
}
