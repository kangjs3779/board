package com.board.board.service;

import com.board.board.dto.BoardListResponseDto;
import com.board.board.entity.Board;
import com.board.board.entity.Member;
import com.board.board.repository.BoardRepository;
import com.board.board.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.board.board.dto.BoardDto;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.time.format.DateTimeFormatter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

/**
 * 게시판 서비스
 */
@Service
@RequiredArgsConstructor
public class BoardService {
    
    private final BoardRepository boardRepository;
    private final MemberRepository memberRepository;
    
    /**
     * 게시판 목록 조회
     * @return 게시판 목록 DTO 리스트
     */
    @Transactional(readOnly = true)
    public Page<BoardListResponseDto> getBoardList(int page) {
        // 페이지 번호 유효성 검증
        if (page < 1) {
            page = 1;
        }
        
        Pageable pageable = PageRequest.of(page - 1, 1, Sort.by("regDateTime").descending());
        
        Page<Board> boardPage = boardRepository.findAllByOrderByRegDateTimeDesc(pageable);
        
        return boardPage.map(board -> BoardListResponseDto.builder()
                .boardIdx(board.getBoardIdx())
                .title(board.getTitle())
                .build());
    }

    /**
     * 게시글 작성
     * @param boardDto 게시글 작성 요청 데이터
     */
    @Transactional
    public void createBoard(BoardDto boardDto) {
        // 회원 아이디로 memberIdx 조회
        Member member = memberRepository.findByLoginId(boardDto.getLoginId())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다."));
        
        // 게시글 저장
        Board board = Board.builder()
                .title(boardDto.getTitle())
                .content(boardDto.getContent())
                .memberIdx(member.getMemberIdx())
                .regDateTime(LocalDateTime.now())
                .modiDateTime(LocalDateTime.now())
                .build();

        if (board == null) {
            throw new IllegalStateException("게시글 생성에 실패했습니다.");
        }
        
        boardRepository.save(board);
    }

    /**
     * 게시글 상세 조회
     * @param id 게시글 식별자
     * @return 게시글 상세 정보
     */
    @Transactional(readOnly = true)
    public BoardDto getBoardById(Long id) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 게시글입니다."));

        Member member = memberRepository.findById(board.getMemberIdx())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다."));
        
        return BoardDto.builder()
            .boardIdx(board.getBoardIdx())
            .title(board.getTitle())
            .content(board.getContent())
            .loginId(member.getLoginId())
            .regDateTime(board.getRegDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
            .build();
    }

    /**
     * 게시글 수정
     * @param boardDto 게시글 수정 요청 데이터
     */
    @Transactional
    public void updateBoard(BoardDto boardDto) {
        Board board = boardRepository.findById(boardDto.getBoardIdx())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 게시글입니다."));

        board.setTitle(boardDto.getTitle());
        board.setContent(boardDto.getContent());
        board.setModiDateTime(LocalDateTime.now());
    }

    /**
     * 게시글 삭제
     * @param id 게시글 식별자
     */
    @Transactional
    public void deleteBoard(Long id) {
        // 게시글 존재 여부 체크
        if (!boardRepository.existsById(id)) {
            throw new IllegalArgumentException("존재하지 않는 게시글입니다.");
        }

        // 게시글 삭제
        boardRepository.deleteById(id);
    }
}
