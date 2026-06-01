package user_service.mapper;


import user_service.dto.request.UserRequestDTO;
import user_service.dto.response.UserResponseDTO;
import user_service.entity.User;

public class UserMapper {
    public static User toEntity(UserRequestDTO userRequestDTO){
        return User.builder()
                .name(userRequestDTO.getName())
                .email(userRequestDTO.getEmail())
                .password(userRequestDTO.getPassword())
                .build();
    }

    public static UserResponseDTO toResponseDto(User user){
        return UserResponseDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }
}
