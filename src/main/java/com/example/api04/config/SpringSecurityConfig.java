package com.example.api04.config;

import com.example.api04.exception.ErrorResponse;
import com.example.api04.jwt.JwtAuthenticationFilter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import tools.jackson.databind.ObjectMapper;

@Configuration
@RequiredArgsConstructor
public class SpringSecurityConfig {

  private final JwtAuthenticationFilter jwtAuthenticationFilter;

  @Bean
  public static PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
      throws Exception {
    return config.getAuthenticationManager();
  }

  @Bean
  SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http.csrf(AbstractHttpConfigurer::disable);
    http.sessionManagement(
        session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
    http.authorizeHttpRequests(authorizeRequests -> {
      authorizeRequests.requestMatchers(HttpMethod.POST, "/api/users").permitAll();
      authorizeRequests.requestMatchers("/api/auth/**").permitAll();
      authorizeRequests.anyRequest().authenticated();
    });

    http.exceptionHandling(exceptionHandling -> {
      exceptionHandling.authenticationEntryPoint(authenticationEntryPoint());
      exceptionHandling.accessDeniedHandler(accessDeniedHandler());
    });

    http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
    http.httpBasic(Customizer.withDefaults());
    return http.build();
  }

  // 401 - Xử lý lỗi sai thông tin đăng nhập
  @Bean
  public AuthenticationEntryPoint authenticationEntryPoint() {

    return (request, response, authException) -> {
      ErrorResponse errorResponse = new ErrorResponse();
      errorResponse.setTimestamp(LocalDateTime.now());
      errorResponse.setStatus(HttpStatus.UNAUTHORIZED.value());
      errorResponse.setError("UNAUTHORIZED");
      errorResponse.setMessage("Bạn cần đăng nhập để truy cập tài nguyên này!");
      errorResponse.setPath(request.getRequestURI());

      response.setContentType("application/json");
      response.setStatus(HttpStatus.UNAUTHORIZED.value());
      new ObjectMapper().writeValue(response.getOutputStream(), errorResponse);
    };
  }

  // 403 - Xử lý lỗi không có quyền truy cập tài nguyên
  @Bean
  public AccessDeniedHandler accessDeniedHandler() {
    return (request, response, accessDeniedException) -> {
      ErrorResponse errorResponse = new ErrorResponse();
      errorResponse.setTimestamp(LocalDateTime.now());
      errorResponse.setStatus(HttpStatus.UNAUTHORIZED.value());
      errorResponse.setError("FORBIDDEN");
      errorResponse.setMessage("Bạn không có quyền truy cập tài nguyên này!");
      errorResponse.setPath(request.getRequestURI());

      response.setContentType("application/json");
      response.setStatus(HttpStatus.UNAUTHORIZED.value());
      new ObjectMapper().writeValue(response.getOutputStream(), errorResponse);
    };
  }
}
