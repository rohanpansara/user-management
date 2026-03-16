package com.userManagement.controller;

import com.userManagement.dto.UserRequestDTO;
import com.userManagement.dto.UserResponseDTO;
import com.userManagement.dto.common.ResponseDTO;
import com.userManagement.service.UserService;
import com.userManagement.util.OnCreate;
import com.userManagement.util.OnUpdate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ResponseDTO<UserResponseDTO>> createUser(@Validated(OnCreate.class) @RequestBody UserRequestDTO userRequestDTO) {
        UserResponseDTO userResponseDTO = userService.createUser(userRequestDTO);
        return new ResponseEntity<>(new ResponseDTO<>(userResponseDTO, "User created successfully"), HttpStatus.OK);
    }

    @PreAuthorize("#id == authentication.principal.id or hasRole('ADMIN')")
    @GetMapping(value = "/{id}")
    public ResponseEntity<ResponseDTO<UserResponseDTO>> fetchUserById(@PathVariable("id") Long id) {
        UserResponseDTO userResponseDTO = userService.getUserById(id);
        return new ResponseEntity<>(new ResponseDTO<>(userResponseDTO, "User found successfully"), HttpStatus.OK);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<ResponseDTO<List<UserResponseDTO>>> fetchAllUsers(@RequestParam(value = "sortBy", defaultValue = "id") String sortBy, @RequestParam(value = "dir", defaultValue = "asc") String dir) {
        List<UserResponseDTO> userResponseDTOList = userService.getAllUsers(sortBy, dir);
        return new ResponseEntity<>(new ResponseDTO<>(userResponseDTOList, "Users found successfully"), HttpStatus.OK);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping(value = "/paginated")
    public ResponseEntity<ResponseDTO<Page<UserResponseDTO>>> fetchAllUsersPaginated(@RequestParam(value = "pageNumber", defaultValue = "0") int pageNumber,
                                                                                     @RequestParam(value = "pageSize", defaultValue = "10") int pageSize,
                                                                                     @RequestParam(value = "sortBy", defaultValue = "id") String sortBy,
                                                                                     @RequestParam(value = "dir", defaultValue = "asc") String dir) {
        Page<UserResponseDTO> userResponseDTOPage = userService.getAllUsers(pageNumber, pageSize, sortBy, dir);
        return new ResponseEntity<>(new ResponseDTO<>(userResponseDTOPage, "Users found successfully"), HttpStatus.OK);
    }

    @PreAuthorize("#id == authentication.principal.id or hasRole('ADMIN')")
    @PutMapping(value = "/{id}")
    public ResponseEntity<ResponseDTO<UserResponseDTO>> updateUser(@PathVariable("id") Long id, @Validated(OnUpdate.class) @RequestBody UserRequestDTO userRequestDTO) {
        UserResponseDTO userResponseDTO = userService.updateUser(id, userRequestDTO);
        return new ResponseEntity<>(new ResponseDTO<>(userResponseDTO, "User updated successfully"), HttpStatus.OK);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<ResponseDTO<Void>> deleteUser(@PathVariable("id") Long id) {
        userService.deleteUser(id);
        return new ResponseEntity<>(new ResponseDTO<>(null, "User deleted successfully"), HttpStatus.OK);
    }

}
