package kh.edu.istad.ecommerce.mapper;

import kh.edu.istad.ecommerce.dto.UserCreateRequest;
import kh.edu.istad.ecommerce.dto.UserResponse;
import kh.edu.istad.ecommerce.dto.UserUpdateRequest;
import kh.edu.istad.ecommerce.model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // Write mapping logic
    // Source type = User entity as parameter
    // Target type = UserResponse dto as return type

    UserResponse MapUserToUserResponse(User user);

    User MapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

    // User MapUserUpdateRequestToUser(UserUpdateRequest userUpdateRequest);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void MapUserUpdateRequestToUser(UserUpdateRequest userUpdateRequest, @MappingTarget User user);

    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

    UserResponse mapUserToUserResponse(User savedUser);
}