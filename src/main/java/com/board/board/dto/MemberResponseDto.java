package com.board.board.dto;

import lombok.*;
import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 회원 정보 응답 DTO
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MemberResponseDto {
    
    /**
     * 회원 식별자
     */
    private Long memberIdx;
    
    /**
     * 회원 로그인 아이디
     */
    private String loginId;
    
    /**
     * 회원 이름
     */
    @NotBlank(message = "이름은 필수 입력 항목입니다.")
    private String memberName;
    
    /**
     * 회원 생년월일
     */
    @NotNull(message = "생년월일은 필수 입력 항목입니다.")
    private LocalDate birthDate;
    
    /**
     * 회원 이메일
     */
    @NotBlank(message = "이메일은 필수 입력 항목입니다.")
    private String email;
}