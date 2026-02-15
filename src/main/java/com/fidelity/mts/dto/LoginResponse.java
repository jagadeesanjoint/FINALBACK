package com.fidelity.mts.dto;

public class LoginResponse {
    private Long userId;
    private String username;
    private Long accountId;

    public LoginResponse(Long userId, String username, Long accountId) {
        this.userId = userId;
        this.username = username;
        this.accountId = accountId;
    }

    // Getters
    public Long getUserId() { return userId; }
    public String getUsername() { return username; }
    public Long getAccountId() { return accountId; }
}