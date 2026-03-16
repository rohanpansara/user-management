package com.userManagement.service;

import com.userManagement.dto.UserRequestDTO;
import com.userManagement.dto.UserResponseDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {

    UserResponseDTO createUser(UserRequestDTO userRequestDTO);

    UserResponseDTO updateUser(Long id, UserRequestDTO userRequestDTO);

    void deleteUser(Long id);

    UserResponseDTO getUserById(Long id);

    UserResponseDTO getUserByEmail(String email);

    List<UserResponseDTO> getAllUsers(String sortBy, String dir);

    Page<UserResponseDTO> getAllUsers(int pageNumber, int pageSize, String sortBy, String dir);

}
