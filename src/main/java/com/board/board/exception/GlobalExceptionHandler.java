package com.board.board.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.board.board.exception.member.DuplicateIdException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(DuplicateIdException.class)
    public String handleDuplicateId(DuplicateIdException e, 
                                   HttpServletRequest request,
                                   RedirectAttributes redirectAttributes) {
        // Flash Attribute로 에러 메시지 전달 (1회성)
        redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        
        // 회원가입 페이지로 리다이렉트
        return "redirect:/member/signup";
    }
    
    @ExceptionHandler(Exception.class)
    public String handleException(Exception e, Model model) {
        // 로그 출력 (실무에서는 Logger 사용 권장)
        System.err.println("예상치 못한 오류 발생: " + e.getMessage());
        e.printStackTrace();
        
        model.addAttribute("errorMessage", "시스템 오류가 발생했습니다. 잠시 후 다시 시도해주세요.");
        return "error";
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public void handleNoResourceFound(NoResourceFoundException e) {
        // 정적 리소스 없음은 무시
    }
}