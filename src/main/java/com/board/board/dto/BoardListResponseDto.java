package com.board.board.dto;

import lombok.*;

/**
 * 게시판 목록 응답 DTO
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BoardListResponseDto {
    
    private Long boardIdx;
    private String title;
}
