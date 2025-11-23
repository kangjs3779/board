package com.board.board.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * 회원 정보 엔티티
 */
@Entity
@Table(name = "Member")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Member {
    
    /**
     * 회원 식별자 (Primary Key)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "memberIdx")
    private Long memberIdx;
    
    /**
     * 회원 로그인 아이디 (중복 불가)
     */
    @Column(name = "loginID", nullable = false, unique = true, length = 30)
    private String loginId;
    
    /**
     * 암호화된 비밀번호
     */
    @Column(name = "password", nullable = false, length = 255)
    private String password;
    
    /**
     * 회원 이름
     */
    @Column(name = "memberName", length = 50)
    private String memberName;
    
    /**
     * 회원 생년월일
     */
    @Column(name = "birthDate")
    private LocalDate birthDate;
    
    /**
     * 회원 이메일
     */
    @Column(name = "email", length = 100)
    private String email;
}