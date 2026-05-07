package com.javadozero.agenda.auth.repository;

import com.javadozero.agenda.auth.enuns.RoleName;
import com.javadozero.agenda.auth.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RoleRepository extends JpaRepository<Role, UUID> {
    Optional<Role> findByRoleName(RoleName roleName);
}