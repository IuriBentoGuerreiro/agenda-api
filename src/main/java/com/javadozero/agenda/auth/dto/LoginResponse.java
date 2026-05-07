package com.javadozero.agenda.auth.dto;

public record LoginResponse(
        String accessToken,
        String refreshToken
) {}
