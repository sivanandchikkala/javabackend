package com.aidrp.users.web;

import com.aidrp.common.ApiResponse;
import com.aidrp.security.JwtUtil;
import com.aidrp.users.model.UserAccount;
import com.aidrp.users.service.UserAccountService;
import com.aidrp.users.web.dto.AuthDtos;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserAccountService userService;

    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil, UserAccountService userService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthDtos.TokenResponse>> login(@Valid @RequestBody AuthDtos.LoginRequest req) {
        Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.username, req.password));
        SecurityContextHolder.getContext().setAuthentication(auth);
        var extra = new HashMap<String, Object>();
        extra.put("role", auth.getAuthorities().iterator().next().getAuthority());
        String token = jwtUtil.generateToken(req.username, extra);
        return ResponseEntity.ok(ApiResponse.ok(new AuthDtos.TokenResponse(token)));
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserAccount>> register(@Valid @RequestBody AuthDtos.RegisterRequest req) {
        var user = userService.register(req.username, req.password, req.role);
        return ResponseEntity.ok(ApiResponse.ok(user));
    }
}




