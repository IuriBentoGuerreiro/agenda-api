package com.javadozero.agenda.auth.service;

import com.javadozero.agenda.auth.dto.UserMeResponse;
import com.javadozero.agenda.auth.model.User;
import com.javadozero.agenda.auth.repository.UserRepository;
import com.javadozero.agenda.exception.InvalidTokenException;
import com.javadozero.agenda.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User save(User user) {
        return userRepository.save(user);
    }

    public User findById(UUID userId) {
        return userRepository.findById(userId).orElseThrow(
                () -> new NotFoundException("Usuário não encontrado")
        );
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElseThrow(
                () -> new NotFoundException("Usuário não encontrado")
        );
    }

    public UserMeResponse getCurrentUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new InvalidTokenException("Usuário não autenticado");
        }

        Object principal = authentication.getPrincipal();

        if (!(principal instanceof User user)) {
            throw new InvalidTokenException("Principal inválido");
        }

        return new UserMeResponse(
                user.getId(),
                user.getUsername(),
                user.getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .toList()
        );
    }

    public User getReference(UUID id) {
        return userRepository.getReferenceById(id);
    }
}
