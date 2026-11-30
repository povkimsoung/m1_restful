package kh.edu.istad.restfulapi.dto;

public record UserUpdateRequest(
        String username,
        String password,
        String fullName,
        Boolean isActive
) {
}
