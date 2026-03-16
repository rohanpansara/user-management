package com.userManagement.util;

import com.userManagement.dto.UserResponseDTO;
import com.userManagement.entity.User;
import org.springframework.data.domain.Sort;

import java.util.List;

public class HelperMethods {

    public UserResponseDTO getResponseDTOFromEntity(User user) {
        return new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getPhoneNumber());
    }

    public List<UserResponseDTO> getResponseDTOFromEntity(List<User> userList) {
        return userList.stream()
                .map(this::getResponseDTOFromEntity)
                .toList();
    }

    public UserResponseDTO getCompleteUserResponseDTOFromEntity(User user) {
        return new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getAge(), user.getPhoneNumber());
    }

    public List<UserResponseDTO> getCompleteUserResponseDTOFromEntity(List<User> userList) {
        return userList.stream()
                .map(this::getCompleteUserResponseDTOFromEntity)
                .toList();
    }

    public static Sort getSort(String sortBy, String dir) {

        if ("password".equalsIgnoreCase(sortBy.trim())) {
            throw new RuntimeException("Invalid sorting parameter");
        }

        return dir.trim().equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
    }

}
