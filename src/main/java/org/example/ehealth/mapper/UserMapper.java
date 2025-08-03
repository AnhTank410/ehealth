package org.example.ehealth.mapper;

import org.example.ehealth.dto.request.UserRequest;
import org.example.ehealth.dto.response.UserResponse;
import org.example.ehealth.entities.Users;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    Users toUsers(UserRequest users);
    UserResponse toUserResponse(Users users);
}
