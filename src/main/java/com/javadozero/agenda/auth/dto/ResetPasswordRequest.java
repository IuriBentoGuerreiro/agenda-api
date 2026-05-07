package com.javadozero.agenda.auth.dto;

public record ResetPasswordRequest(
        String token,
        String newPassword
) {}
