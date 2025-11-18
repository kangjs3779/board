package com.board.board.dto;

import lombok.*;
import jakarta.validation.constraints.*;

/**
 * 게시글 DTO
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BoardDto {
    
    /**
     * 게시글 식별자
     */
    private Long boardIdx;
    
    /**
     * 게시판 제목
     */
    @Size(max = 100, message = "제목은 100자 이하여야 합니다.")
    private String title;
    
    /**
     * 게시판 내용
     */
    private String content;

    /**
     * 작성자
     */
    private String loginId;
    
    /**
     * 등록일시
     */
    private String regDateTime;
}
