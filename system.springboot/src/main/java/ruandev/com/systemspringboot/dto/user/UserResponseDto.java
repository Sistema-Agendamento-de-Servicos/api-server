package ruandev.com.systemspringboot.dto.user;

import ruandev.com.systemspringboot.domain.User;

public record UserResponseDto(Long id, String name, String phone, String email) {
    public static UserResponseDto from(User value) {
        return new UserResponseDto(value.getId(), value.getName(), value.getPhone(), value.getEmail());
    }
}
