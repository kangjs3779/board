package com.board.board.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.board.board.service.CustomMemberDetailsService;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final CustomMemberDetailsService customMemberDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // CSRF 보호 비활성화 (개발 단계에서만 사용, 프로덕션에서는 활성화 필요)
            // .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                // 로그인 페이지와 정적 리소스는 인증 없이 접근 가능
                .requestMatchers("/login", "/member/signup", "/member/signup/process", "/css/**", "/js/**", "/images/**").permitAll()
                // 그 외 모든 요청은 인증 필요
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                // 커스텀 로그인 페이지 경로 설정
                .loginPage("/login")
                // 로그인 처리 URL (Spring Security가 자동으로 처리)
                .loginProcessingUrl("/login/process")
                // 로그인 성공 시 이동할 페이지
                // true이면 내가 지정한 페이지로 이동하고 false이면 사용자가 원래 가려고 했던 곳으로 이동한다
                .defaultSuccessUrl("/board/list", true)
                // 로그인 실패 시 이동할 페이지
                .failureUrl("/login?error=true")
                .permitAll()
            )
            .userDetailsService(customMemberDetailsService)
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout=true")
                .permitAll()
            );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // 비밀번호 암호화를 위한 인코더
        return new BCryptPasswordEncoder();
    }
}