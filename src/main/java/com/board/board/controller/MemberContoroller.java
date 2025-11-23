package com.board.board.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.board.board.service.MemberService;
import lombok.RequiredArgsConstructor;
import com.board.board.dto.SignupRequestDto;
import com.board.board.exception.member.DuplicateIdException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import com.board.board.dto.MemberResponseDto;

@Controller
@RequestMapping("/member")
@RequiredArgsConstructor
public class MemberContoroller {

    private final MemberService memberService;
    private static final String VIEW_SIGNUP = "member/signup";
    private static final String VIEW_MYPAGE = "member/mypage";

    // 회원가입 페이지 이동
    @GetMapping("/signup")
    public String signupView(@ModelAttribute("form") SignupRequestDto dto) 
    {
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

    // 마이페이지 조회
    @GetMapping("/mypage")
    public String myPageView(
        Model model, 
        @AuthenticationPrincipal UserDetails userDetails)
    {
        // 회원 정보 조회
        MemberResponseDto memberDto = memberService.getMemberInfo(userDetails.getUsername());
        model.addAttribute("member", memberDto);

        return VIEW_MYPAGE;
    }

    // 마이페이지 수정 페이지 이동
    @GetMapping("/modify")
    public String myPageModifyView(
        Model model, 
        @AuthenticationPrincipal UserDetails userDetails)
    {
        MemberResponseDto memberDto = memberService.getMemberInfo(userDetails.getUsername());
        model.addAttribute("member", memberDto);

        return "member/modify";
    }

    // 마이페이지 수정 처리
    @PostMapping("/mypage/modify")
    public String myPageModifyProcess(
        @Valid @ModelAttribute("form") MemberResponseDto memberDto,
        BindingResult bindingResult,
        RedirectAttributes redirectAttributes,
        @AuthenticationPrincipal UserDetails userDetails,
        Model model)
    {
        
        if (bindingResult.hasErrors()) {
            String errorMessage = bindingResult.getFieldErrors().get(0).getDefaultMessage();
            model.addAttribute("errorMessage", errorMessage);
        }

        try {
            memberService.updateMemberInfo(memberDto, userDetails.getUsername());

            redirectAttributes.addFlashAttribute("successMessage", "회원 정보 수정이 완료되었습니다.");

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        
        return "redirect:/" + VIEW_MYPAGE;
    }
}
