package com.board.board.repository;

import com.board.board.entity.Board;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * 게시글 Repository
 */
@Repository
public interface BoardRepository extends JpaRepository<Board, Long> {
    
}
