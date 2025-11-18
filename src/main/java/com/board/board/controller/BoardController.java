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
    public String boardList(Model model) 
    {
        // 리스트 조회
        List<BoardListResponseDto> boards = boardService.getBoardList();

        // 모델에 게시글 리스트 추가
        model.addAttribute("boards", boards);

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

    // // 게시글 삭제 처리
    // @PostMapping("/delete/process")
    // public String boardDeleteProcess(
    //     @PathVariable("id") Long id,
    //     RedirectAttributes redirectAttributes,
    //     Model model) 
    // {
    //     try {
    //         boardService.deleteBoard(id);
    //         redirectAttributes.addFlashAttribute("successMessage", "게시글 삭제가 완료되었습니다.");
    //     } catch (Exception e) {
    //         model.addAttribute("errorMessage", "게시글 삭제 처리 중 오류가 발생했습니다.");
    //         return VIEW_BOARD_LIST;
    //     }
    // }
}
