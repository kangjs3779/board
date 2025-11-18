package com.board.board.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 게시판 정보 엔티티
 */
@Entity
@Table(name = "Board")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Board {
    
    /**
     * 게시판 식별자 (Primary Key)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "boardIdx")
    private Long boardIdx;
    
    /**
     * 회원 식별자 (Member 테이블과의 외래키)
     */
    @Column(name = "memberIdx", nullable = false)
    private Long memberIdx;
    
    /**
     * 게시판 제목
     */
    @Column(name = "title", length = 100)
    private String title;
    
    /**
     * 게시판 내용
     */
    @Column(name = "content")
    private String content;
    
    /**
     * 등록일시
     */
    @Column(name = "regDateTime")
    private LocalDateTime regDateTime;
    
    /**
     * 수정일시
     */
    @Column(name = "modiDateTime")
    private LocalDateTime modiDateTime;
}
