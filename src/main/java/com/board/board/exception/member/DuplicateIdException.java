package com.board.board.exception.member;

/**
 * 중복 아이디 예외
 * Why: 회원가입 시 이미 존재하는 아이디일 때 발생
 */
public class DuplicateIdException extends RuntimeException {
    
    public DuplicateIdException(String message) {
        super(message);
    }
    
    public DuplicateIdException(String message, Throwable cause) {
        super(message, cause);
    }
}