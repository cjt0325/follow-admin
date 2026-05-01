package com.follow.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable() // 禁用 CSRF（前后端分离通常不需要）
                .authorizeRequests()
                // 放行登录接口（注意要加上 context-path /api）
                .antMatchers("/api/system/login").permitAll()
                // 放行 Swagger 文档
                .antMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                // 暂时放行所有请求（方便测试，后续加上 JWT 过滤器后再改回来）
                .anyRequest().permitAll();

        return http.build();
    }
}
