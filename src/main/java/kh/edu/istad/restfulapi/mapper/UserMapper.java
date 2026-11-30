package kh.edu.istad.restfulapi.mapper;


import kh.edu.istad.restfulapi.dto.UserCreateRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;
import kh.edu.istad.restfulapi.dto.UserUpdateRequest;
import kh.edu.istad.restfulapi.model.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper{
    // Write mapping logic
    // Source Type
    // Target Type

    UserResponse mapUserToUserResponse(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "isActive", ignore = true)
    @Mapping(target = "customer", ignore = true)
    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "customer", ignore = true)
    void mapUserUpdateRequestToUser(
            UserUpdateRequest userUpdateRequest,
            @MappingTarget User user
    );

}
