package com.aidrp.users.web.dto;

import com.aidrp.users.model.Role;
import jakarta.validation.constraints.NotBlank;

public class AuthDtos {
    public static class LoginRequest {
        @NotBlank public String username;
        @NotBlank public String password;
    }
    public static class RegisterRequest {
        @NotBlank public String username;
        @NotBlank public String password;
        public Role role;
    }
    public static class TokenResponse {
        public String token;
        public TokenResponse(String token) { this.token = token; }
    }
}




