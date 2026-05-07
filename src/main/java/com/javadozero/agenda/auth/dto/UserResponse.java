package com.javadozero.agenda.auth.dto;


import com.javadozero.agenda.auth.model.Role;

import java.util.Set;

public record UserResponse(
        String username,
        String password,

        Set<Role> roles
) {}
