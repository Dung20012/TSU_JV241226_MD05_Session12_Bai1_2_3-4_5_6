package com.example.session_12.controller;

import com.example.session_12.config.jwt.JWTProvider;
import com.example.session_12.entity.Account;
import com.example.session_12.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;
    private final JWTProvider jwtProvider;
    private static final Logger logger = LoggerFactory.getLogger(AccountController.class);

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Account account) {
        try {
            Account saved = accountService.register(account);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            logger.error("Lỗi đăng ký tài khoản: {}", e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Đăng nhập
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Account account) {
        return accountService.login(account.getUsername(), account.getPassword())
                .map(a -> ResponseEntity.ok(jwtProvider.generateToken(a.getUsername())))
                .orElse(ResponseEntity.status(401).body("Username or password is incorrect"));
    }
}
