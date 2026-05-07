package com.javadozero.agenda.auth.dto;

public record LoginRequest(
        String username,
        String password
) {}
