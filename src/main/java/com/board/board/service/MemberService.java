package com.board.board.service;

import com.board.board.dto.MemberResponseDto;
import com.board.board.dto.SignupRequestDto;
import com.board.board.entity.Member;
import com.board.board.exception.member.DuplicateIdException;
import com.board.board.repository.MemberRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class MemberService {
    
    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    
    /**
     * 아이디 중복 체크
     * @param loginId 확인할 로그인 ID
     * @return 존재하면 true, 없으면 false
     */
    public boolean checkDuplicateId(String loginId) 
    {
        return memberRepository.existsByLoginId(loginId);
    }
    
    /**
     * 회원가입 처리
     * @param dto 회원가입 요청 데이터
     * @throws DuplicateIdException 중복 아이디일 경우 발생
     */
    @Transactional
    public void signup(SignupRequestDto dto) throws DuplicateIdException 
    {
        // 중복 아이디 체크
        if (checkDuplicateId(dto.getLoginId())) {
            throw new DuplicateIdException("이미 등록된 아이디입니다.");
        }
        
        // 비밀번호 암호화
        String encryptedPassword = passwordEncoder.encode(dto.getPassword());
        
        // 생년월일 문자열 → LocalDate 변환
        LocalDate birthDate = null;
        if (dto.getBirthDate() != null && !dto.getBirthDate().isEmpty()) {
            birthDate = LocalDate.parse(dto.getBirthDate(), DateTimeFormatter.ISO_DATE);
        }
        
        // Member 엔티티 생성
        Member member = Member.builder()
                .loginId(dto.getLoginId())
                .password(encryptedPassword)
                .memberName(dto.getMemberName())
                .birthDate(birthDate)
                .email(dto.getEmail())
                .build();
        
        // DB에 저장
        memberRepository.save(member);
    }

    /**
     * 회원 정보 조회
     * @param loginId 조회할 회원 로그인 ID
     * @return MemberResponseDto 회원 정보
     */
    @Transactional(readOnly = true)
    public MemberResponseDto getMemberInfo(String loginId) {
        // 회원 정보 조회
        Member member = memberRepository.findByLoginId(loginId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다."));

        // 회원 정보 반환
        return MemberResponseDto.builder()
                .memberIdx(member.getMemberIdx())
                .loginId(member.getLoginId())
                .memberName(member.getMemberName())
                .birthDate(member.getBirthDate())
                .email(member.getEmail())
                .build();
    }

    /**
     * 회원 정보 수정
     * @param memberDto 회원 정보 수정 요청 데이터
     */
    @Transactional
    public void updateMemberInfo(MemberResponseDto memberDto, String loginId) {
        // 회원 정보 수정
        Member member = memberRepository.findByLoginId(loginId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다."));

        // 회원 정보 수정
        member.setMemberName(memberDto.getMemberName());
        member.setBirthDate(memberDto.getBirthDate());
        member.setEmail(memberDto.getEmail());
    }
}