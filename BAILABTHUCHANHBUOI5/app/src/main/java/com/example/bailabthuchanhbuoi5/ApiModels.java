package com.example.bailabthuchanhbuoi5;

public class ApiModels {

    public static class AuthRequest {
        public String email;
        public String password;

        public AuthRequest(String email, String password) {
            this.email = email;
            this.password = password;
        }
    }

    public static class ApiResponse {
        public String message;
    }
}
