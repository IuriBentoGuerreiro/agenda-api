package com.javadozero.agenda.auth.mapper;

import com.javadozero.agenda.auth.dto.UserResponse;
import com.javadozero.agenda.auth.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toResponse(User user);
}
