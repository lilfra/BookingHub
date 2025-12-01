package com.bookinghub.bookinghub.controller;

import com.bookinghub.bookinghub.dto.LoginRequest;
import com.bookinghub.bookinghub.dto.ResponseLogin;
import com.bookinghub.bookinghub.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth/login")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping
    public ResponseLogin login(@RequestBody LoginRequest loginRequest) {
        return authService.login(loginRequest);
    }

}
