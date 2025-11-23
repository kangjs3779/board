package com.board.board.repository;

import com.board.board.entity.Board;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * 게시글 Repository
 */
@Repository
public interface BoardRepository extends JpaRepository<Board, Long> 
{
    /**
     * 등록일시 기준 내림차순으로 모든 게시글 조회
     * @return 등록일시 내림차순 정렬된 게시글 목록
     */
    Page<Board> findAllByOrderByRegDateTimeDesc(Pageable pageable);    
}
