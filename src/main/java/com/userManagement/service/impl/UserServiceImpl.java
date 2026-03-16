package com.userManagement.service.impl;

import com.userManagement.dto.UserRequestDTO;
import com.userManagement.dto.UserResponseDTO;
import com.userManagement.entity.User;
import com.userManagement.repository.UserRepository;
import com.userManagement.service.UserService;
import com.userManagement.util.HelperMethods;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.userManagement.util.HelperMethods.getSort;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    private final HelperMethods helperMethods;

    @Override
    public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {

        Optional<User> optionalUser = userRepository.findByEmail(userRequestDTO.getEmail().trim());

        if (optionalUser.isPresent()) {
            throw new RuntimeException("User already exists for this email");
        }

        User user = new User();
        user.setName(userRequestDTO.getName().trim());
        user.setEmail(userRequestDTO.getEmail().trim());
        user.setPassword(passwordEncoder.encode(userRequestDTO.getPassword()));
        user.setRole(userRequestDTO.getRole());
        user.setAge(userRequestDTO.getAge());
        user.setPhoneNumber(userRequestDTO.getPhoneNumber());

        User savedUser = userRepository.save(user);

        return helperMethods.getResponseDTOFromEntity(savedUser);

    }

    @Override
    public UserResponseDTO updateUser(Long id, UserRequestDTO userRequestDTO) {

        User user = userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("User not found")
        );

        if (userRequestDTO.getName() != null && !user.getName().equalsIgnoreCase(userRequestDTO.getName())) {
            user.setName(userRequestDTO.getName().trim());
        }

        if (userRequestDTO.getEmail() != null && !user.getEmail().equalsIgnoreCase(userRequestDTO.getEmail())) {
            Optional<User> optionalUser = userRepository.findByEmail(userRequestDTO.getEmail().trim());
            if (optionalUser.isPresent()) {
                throw new RuntimeException("User already exists for this email");
            }
            user.setEmail(userRequestDTO.getEmail().trim());
        }

        if (userRequestDTO.getPhoneNumber() != null && !user.getPhoneNumber().equalsIgnoreCase(userRequestDTO.getPhoneNumber())) {
            user.setPhoneNumber(userRequestDTO.getPhoneNumber());
        }

        User updatedUser = userRepository.save(user);
        return helperMethods.getCompleteUserResponseDTOFromEntity(updatedUser);

    }

    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("User not found")
        );

        userRepository.delete(user);
    }

    @Override
    public UserResponseDTO getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("User not found")
        );

        return helperMethods.getCompleteUserResponseDTOFromEntity(user);
    }

    @Override
    public UserResponseDTO getUserByEmail(String email) {
        return null;
    }

    @Override
    public List<UserResponseDTO> getAllUsers(String sortBy, String dir) {

        Sort sort = getSort(sortBy, dir);

        List<User> userList = userRepository.findAll(sort);

        return helperMethods.getCompleteUserResponseDTOFromEntity(userList);
    }

    @Override
    public Page<UserResponseDTO> getAllUsers(int pageNumber, int pageSize, String sortBy, String dir) {
        Sort sort = getSort(sortBy, dir);

        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

        Page<User> userPage = userRepository.findAll(pageable);

        return userPage.map(helperMethods::getCompleteUserResponseDTOFromEntity);
    }
}
