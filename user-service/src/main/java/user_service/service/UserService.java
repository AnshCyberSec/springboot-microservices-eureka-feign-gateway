package user_service.service;

import user_service.dto.request.UserRequestDTO;
import user_service.dto.response.UserResponseDTO;

import java.util.List;

public interface UserService {
    UserResponseDTO createUser(UserRequestDTO userRequestDTO);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO getUserById(Long id);

    UserResponseDTO updateUser(Long id,UserRequestDTO userRequestDTO);

    void deleteUser(Long id);
}
