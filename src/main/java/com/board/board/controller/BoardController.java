package com.board.board.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import com.board.board.service.BoardService;
import lombok.RequiredArgsConstructor;
import com.board.board.dto.BoardListResponseDto;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.List;
import org.springframework.data.domain.Page;
import java.time.LocalDate;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import com.board.board.dto.BoardDto;

/**
 * 게시판 관련 컨트롤러
 */
@Controller
@RequestMapping("/board")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    private static final String VIEW_BOARD_WRITE = "board/write";
    private static final String VIEW_BOARD_LIST = "board/list";
    private static final String VIEW_BOARD_DETAIL = "board/detail";
    private static final String VIEW_BOARD_MODIFY = "board/modify";


    // 게시글 리스트 조회
    @GetMapping("/list")
    public String boardList(
        @RequestParam(value = "page", defaultValue = "1") int page,    
        Model model) 
    {
        // 페이징된 리스트 조회
        Page<BoardListResponseDto> boardPage = boardService.getBoardList(page);
        
        // 모델에 추가
        model.addAttribute("boards", boardPage.getContent());
        model.addAttribute("boardPage", boardPage);

        // boardPage의 모든 정보 출력
        System.out.println("=== Page 정보 ===");
        System.out.println("현재 페이지 번호 (0부터 시작): " + boardPage.getNumber());
        System.out.println("현재 페이지 번호 (1부터 시작): " + (boardPage.getNumber() + 1));
        System.out.println("페이지 크기: " + boardPage.getSize());
        System.out.println("전체 항목 수: " + boardPage.getTotalElements());
        System.out.println("전체 페이지 수: " + boardPage.getTotalPages());
        System.out.println("현재 페이지 항목 수: " + boardPage.getNumberOfElements());
        System.out.println("첫 페이지 여부: " + boardPage.isFirst());
        System.out.println("마지막 페이지 여부: " + boardPage.isLast());
        System.out.println("다음 페이지 존재: " + boardPage.hasNext());
        System.out.println("이전 페이지 존재: " + boardPage.hasPrevious());
        System.out.println("==================");

        return VIEW_BOARD_LIST;
    }

    // 게시글 작성 페이지 
    @GetMapping("/write")
    public String boardWrite(
        Model model,
        @AuthenticationPrincipal UserDetails userDetails)
    {
        if (userDetails == null) {
            return "redirect:/login";
        }

        // 작성자 추가
        model.addAttribute("loginId", userDetails.getUsername());

        // 작성일자 추가
        model.addAttribute("regDateTime", LocalDate.now());

        return VIEW_BOARD_WRITE;
    }

    // 게시글 작성 처리
    @PostMapping("/write/process")
    public String boardWriteProcess(
        @Valid @ModelAttribute("form") BoardDto boardDto,
        BindingResult bindingResult,
        RedirectAttributes redirectAttributes,
        Model model)
    {
        if (bindingResult.hasErrors()) {
            String errorMessage = bindingResult.getFieldErrors().get(0).getDefaultMessage();
            model.addAttribute("errorMessage", errorMessage);
            return VIEW_BOARD_WRITE;
        }

        try {
            boardService.createBoard(boardDto);

            redirectAttributes.addFlashAttribute("successMessage", "게시글 작성이 완료되었습니다.");

        } catch (Exception e) {
            model.addAttribute("errorMessage", "게시글 작성 처리 중 오류가 발생했습니다.");
            return VIEW_BOARD_WRITE;
        }

        return "redirect:/" + VIEW_BOARD_LIST;
    }

    // 게시글 상세 조회
    @GetMapping("/detail/{id}")
    public String boardDetail(
        @PathVariable("id") Long id,
        Model model,
        @AuthenticationPrincipal UserDetails userDetails)
    {
        if (userDetails == null) {
            return "redirect:/login";
        }

        // 상세 조회
        BoardDto board = boardService.getBoardById(id);
        model.addAttribute("board", board);

        return VIEW_BOARD_DETAIL;
    }

    // 게시글 수정 페이지 이동
    @GetMapping("/modify/{id}")
    public String boardModify(@PathVariable("id") Long id, Model model) 
    {
        // 수정 페이지 이동
        BoardDto board = boardService.getBoardById(id);
        model.addAttribute("board", board);

        return VIEW_BOARD_MODIFY;
    }

    // 게시글 수정 처리
    @PostMapping("/modify/process")
    public String boardModifyProcess(
        @Valid @ModelAttribute("form") BoardDto boardDto,
        BindingResult bindingResult,
        RedirectAttributes redirectAttributes,
        Model model) 
    {
        if (bindingResult.hasErrors()) {
            String errorMessage = bindingResult.getFieldErrors().get(0).getDefaultMessage();
            model.addAttribute("errorMessage", errorMessage);
            return VIEW_BOARD_MODIFY;
        }
        
        try {
            boardService.updateBoard(boardDto);

            redirectAttributes.addFlashAttribute("successMessage", "게시글 수정이 완료되었습니다.");

        } catch (Exception e) {
            model.addAttribute("errorMessage", "게시글 수정 처리 중 오류가 발생했습니다.");
            return VIEW_BOARD_MODIFY;
        }

        return "redirect:/" + VIEW_BOARD_LIST;
    }

    // 게시글 삭제 처리
    @PostMapping("/delete/{id}")
    public String boardDeleteProcess(
        @PathVariable("id") Long id,
        RedirectAttributes redirectAttributes)
    {
        try {
            boardService.deleteBoard(id);
            redirectAttributes.addFlashAttribute("successMessage", "게시글 삭제가 완료되었습니다.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "게시글 삭제 처리 중 오류가 발생했습니다.");
        }
        return "redirect:/" + VIEW_BOARD_LIST;
    }
}
