
package com.smart_parking.smart_parking.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.smart_parking.smart_parking.service.CustomUserDetailsService;
import org.springframework.security.web.AuthenticationEntryPoint;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import jakarta.servlet.DispatcherType;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            AuthenticationProvider authenticationProvider,
            JwtAuthenticationFilter jwtAuthenticationFilter
    ) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                // JWT authentication is stateless
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .authenticationProvider(authenticationProvider)
                .exceptionHandling(exception -> exception

                        .authenticationEntryPoint((request, response, authException) -> {

                            response.sendError(
                                    HttpServletResponse.SC_UNAUTHORIZED,
                                    "Unauthorized"
                            );
                        })

                        .accessDeniedHandler((request, response, accessDeniedException) -> {

                            response.sendError(
                                    HttpServletResponse.SC_FORBIDDEN,
                                    "Access Denied"
                            );
                        })
                )

                .authorizeHttpRequests(auth -> auth
                        // Allow Spring Boot error dispatches
                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                        .requestMatchers(
                                HttpMethod.POST,
                                "/user/register",
                                "/user/login"
                        ).permitAll()

                        .requestMatchers(
                                HttpMethod.POST,
                                "/parking-location/create",
                                "/parking-floor/create",
                                "/parking-slot/create",
                                "/payment"
                        ).hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST,
                                "/reservation/create",
                                "/vehicle/register",
                                "/parking-session/create")
                        .hasRole("USER")
                        .requestMatchers(HttpMethod.PATCH,
                                "/parking-session/*/exit",
                                "/reservation/*/cancel",
                                "/reservation/*/update")
                        .hasRole("USER")
                        .requestMatchers(HttpMethod.GET,
                                "/parking-location/get",
                                "/parking-location/*/get",
                                "/parking-floor/get",
                                "/parking-floor/*/get",
                                "/parking-floor/location/*/get",
                                "/parking-slot/get",
                                "/parking-slot/*/get",
                                "/parking-slot/floor/*/get",
                                "/parking-slot/available")
                        .permitAll()
                        .requestMatchers(HttpMethod.GET,
                                "/reservation/get/my-reservation",
                                "/reservation/*/get",
                                "/reservation/get/history"
                               )
                        .hasRole("USER")
                        .requestMatchers(HttpMethod.GET,
                                "/reservation/get/public")
                        .permitAll()
                        .anyRequest().authenticated()
                )

                // Register JWT filter before Spring Security's username/password filter
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }

    @Bean
    public FilterRegistrationBean<JwtAuthenticationFilter>
    jwtFilterRegistration(JwtAuthenticationFilter filter) {

        FilterRegistrationBean<JwtAuthenticationFilter> registration =
                new FilterRegistrationBean<>(filter);

        registration.setEnabled(false);

        return registration;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authenticationProvider(
            CustomUserDetailsService userDetailService,
            PasswordEncoder passwordEncoder
    ) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationProvider authenticationProvider
    ) {
        return new ProviderManager(authenticationProvider);
    }
}
