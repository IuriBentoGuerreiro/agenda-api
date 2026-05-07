package com.javadozero.agenda.auth.service;

import com.javadozero.agenda.auth.enuns.RoleName;
import com.javadozero.agenda.auth.model.Role;
import com.javadozero.agenda.auth.repository.RoleRepository;
import com.javadozero.agenda.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;

    public Role findByname(RoleName roleName){
        return roleRepository.findByRoleName(roleName).orElseThrow(
                ()-> new NotFoundException("Não encontrado")
        );
    }
}
