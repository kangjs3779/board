package com.board.board.service;

import com.board.board.entity.Member;
import com.board.board.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomMemberDetailsService implements UserDetailsService {
    
    private final MemberRepository memberRepository;
    
    /**
     * 로그인 아이디로 사용자 정보 조회
     * @param loginId 로그인 아이디 (username 파라미터로 전달됨)
     * @return UserDetails 사용자 정보와 권한 정보
     * @throws UsernameNotFoundException 사용자를 찾을 수 없을 때 발생
     */
    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String loginId) throws UsernameNotFoundException {
        // 1. DB에서 사용자 조회
        Member member = memberRepository.findByLoginId(loginId)
                .orElseThrow(() -> new UsernameNotFoundException("아이디 또는 비밀번호가 잘못되었습니다."));

        // 2. 권한 정보 설정 (현재는 기본 권한만 부여)
        List<GrantedAuthority> authorities = new ArrayList<>();
        authorities.add(new SimpleGrantedAuthority("ROLE_USER")); // 기본 사용자 권한

        // 3. UserDetails 객체 생성 및 반환
        return User.builder()
                .username(member.getLoginId())      // 로그인 아이디
                .password(member.getPassword())      // 암호화된 비밀번호
                .authorities(authorities)            // 권한 목록
                .build();
    }
}