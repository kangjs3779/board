package com.board.board.repository;

import com.board.board.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * 회원 Repository
 * Why: Member 엔티티에 대한 DB 쿼리를 담당
 */
@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    
    /**
     * loginId로 회원 존재 여부 확인
     * @param loginId 확인할 로그인 ID
     * @return 존재하면 true, 없으면 false
     */
    boolean existsByLoginId(String loginId);
    
    /**
     * loginId로 회원 조회
     * @param loginId 조회할 로그인 ID
     * @return Optional<Member> (있으면 Member, 없으면 empty)
     */
    Optional<Member> findByLoginId(String loginId);
}