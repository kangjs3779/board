/**
 * 비밀번호 일치 여부 확인 스크립트
 */
(function() {
    'use strict';
    
    document.addEventListener('DOMContentLoaded', function() {
        const password = document.getElementById('password');
        const passwordConfirm = document.getElementById('passwordConfirm');
        const message = document.getElementById('passwordConfirmMessage');
        const form = document.querySelector('form');

        // 요소가 없으면 중단 (다른 페이지에서 오류 방지)
        if (!password || !passwordConfirm || !message) {
            return;
        }

        /**
         * 비밀번호 일치 여부 확인
         */
        function checkPassword() {
            const pwd = password.value;
            const pwdConfirm = passwordConfirm.value;

            if (pwdConfirm === '') {
                // 비어있을 때
                clearValidation();
            } else if (pwd === pwdConfirm) {
                // 일치할 때
                showSuccess();
            } else {
                // 불일치할 때
                showError();
            }
        }

        /**
         * 성공 상태 표시
         */
        function showSuccess() {
            message.textContent = '✓ 비밀번호가 일치합니다';
            message.className = 'success-text';
            passwordConfirm.classList.remove('error');
            passwordConfirm.classList.add('success');
        }

        /**
         * 에러 상태 표시
         */
        function showError() {
            message.textContent = '✗ 비밀번호가 일치하지 않습니다';
            message.className = 'error-text';
            passwordConfirm.classList.remove('success');
            passwordConfirm.classList.add('error');
        }

        /**
         * 검증 상태 초기화
         */
        function clearValidation() {
            message.textContent = '';
            message.className = '';
            passwordConfirm.classList.remove('error', 'success');
        }

        // 이벤트 리스너 등록
        passwordConfirm.addEventListener('input', checkPassword);
        
        password.addEventListener('input', function() {
            if (passwordConfirm.value !== '') {
                checkPassword();
            }
        });

        // 초기화
        clearValidation();
        
        // 폼 제출 시 최종 검증
        if (form) {
            form.addEventListener('submit', function(e) {
                if (password.value !== passwordConfirm.value) {
                    e.preventDefault();
                    alert('비밀번호가 일치하지 않습니다.');
                    passwordConfirm.focus();
                }
            });
        }
    });
})();
