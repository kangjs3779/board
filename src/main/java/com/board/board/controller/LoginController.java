package com.board.board.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login(
            @RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            @AuthenticationPrincipal UserDetails userDetails,
            RedirectAttributes redirectAttributes,
            Model model) 
    {
        if (userDetails != null) {
            redirectAttributes.addFlashAttribute("successMessage", "이미 인증 처리 완료 되었습니다.");
            return "redirect:/board/list";
        }

        if (error != null) {
            model.addAttribute("errorMessage", "아이디 또는 비밀번호가 잘못되었습니다.");
        }
        
        if (logout != null) {
            model.addAttribute("successMessage", "로그아웃되었습니다.");
        }
        
        // 랜딩되는 view 파일 이름을 반환
        return "member/login";
    }
}