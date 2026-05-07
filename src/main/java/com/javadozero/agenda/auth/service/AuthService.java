package com.javadozero.agenda.auth.service;

import com.javadozero.agenda.auth.dto.LoginRequest;
import com.javadozero.agenda.auth.dto.LoginResponse;
import com.javadozero.agenda.auth.dto.RefreshTokenRequest;
import com.javadozero.agenda.auth.dto.UserResponse;
import com.javadozero.agenda.auth.enuns.RoleName;
import com.javadozero.agenda.auth.mapper.UserMapper;
import com.javadozero.agenda.auth.model.Role;
import com.javadozero.agenda.auth.model.User;
import com.javadozero.agenda.auth.repository.PasswordResetTokenRepository;
import com.javadozero.agenda.auth.utils.JwtUtil;
import com.javadozero.agenda.exception.InvalidTokenException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final UserMapper userMapper;
    private final PasswordResetTokenRepository passwordResetTokenRepository;

    public ResponseEntity<LoginResponse> login(LoginRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.username(),
                                request.password()
                        )
                );

        User user = (User) authentication.getPrincipal();

        assert user != null;

        String accessToken = jwtUtil.generateAccessToken(user.getUsername());
        String refreshToken = jwtUtil.generateRefreshToken(user.getUsername());

        return ResponseEntity.ok(
                new LoginResponse(accessToken, refreshToken)
        );
    }

    public UserResponse register(LoginRequest request) {
        String encryptedPassword = passwordEncoder.encode(request.password());

        Role userRole = roleService.findByname(RoleName.ROLE_USER);

        Set<Role> roles = Set.of(userRole);

        User newUser = new User(
                request.username(),
                encryptedPassword,
                roles
        );

        return userMapper.toResponse(userService.save(newUser));
    }

    public ResponseEntity<LoginResponse> refreshToken(RefreshTokenRequest request) {

        String refreshToken = request.refreshToken();

        if (!jwtUtil.validateRefreshToken(refreshToken)) {
            throw new InvalidTokenException("Refresh token inválido ou expirado");
        }

        String username = jwtUtil.extractUsername(refreshToken);

        User user = userService.findByUsername(username);

        String newAccessToken = jwtUtil.generateAccessToken(username);
        String newRefreshToken = jwtUtil.generateRefreshToken(username);

        return ResponseEntity.ok(
                new LoginResponse(newAccessToken, newRefreshToken)
        );
    }
}
