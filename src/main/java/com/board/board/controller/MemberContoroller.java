package com.board.board.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.board.board.service.MemberService;
import lombok.RequiredArgsConstructor;
import com.board.board.dto.SignupRequestDto;
import com.board.board.exception.member.DuplicateIdException;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/member")
@RequiredArgsConstructor
public class MemberContoroller {

    private final MemberService memberService;
    private static final String VIEW_SIGNUP = "member/signup";

    // 회원가입 페이지 이동
    @GetMapping("/signup")
    public String signup(@ModelAttribute("form") SignupRequestDto dto) 
    {
        System.out.println("dto: " + dto);
        return VIEW_SIGNUP;
    }

    // 회원가입 처리
    @PostMapping("/signup/process")
    public String signupProcess(
        @Valid @ModelAttribute("form") SignupRequestDto dto, // 폼 데이터를 바인딩하는 객체
        BindingResult bindingResult, // 유효성 검증 결과를 저장하는 객체
        RedirectAttributes redirectAttributes, // 리다이렉트 시 데이터를 전달하는 Spring Framework의 기능
        Model model) 
    {

        // 유효성 검증 실패 시, 메세지 노출
        if (bindingResult.hasErrors()) {
            String errorMessage = bindingResult.getFieldErrors().get(0).getDefaultMessage();
            model.addAttribute("errorMessage", errorMessage);
            return VIEW_SIGNUP;
        }

        // 회원가입 처리
        try {
            memberService.signup(dto);

            // 회원가입 성공 메세지 추가
            redirectAttributes.addFlashAttribute("successMessage", "회원가입이 완료되었습니다.");

        } catch (DuplicateIdException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return VIEW_SIGNUP;
            
        } catch (Exception e) {
            model.addAttribute("errorMessage", "회원가입 처리 중 오류가 발생했습니다.");
            return VIEW_SIGNUP;
        }
        
        return "redirect:/member/login";
    }
    
}
