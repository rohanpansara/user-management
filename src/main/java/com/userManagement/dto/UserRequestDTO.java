package com.userManagement.dto;

import com.userManagement.enumeration.UserRole;
import com.userManagement.util.OnCreate;
import com.userManagement.util.OnUpdate;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequestDTO {

    @Size(min = 3, message = "Name must be at least 3 characters", groups = {OnCreate.class, OnUpdate.class})
    @NotBlank(message = "Name is required", groups = OnCreate.class)
    private String name;

    @Email(message = "Invalid email format", groups = {OnCreate.class, OnUpdate.class})
    @NotBlank(message = "Email is required", groups = OnCreate.class)
    private String email;

    @Size(min = 6, message = "Password must be at least 6 characters", groups = {OnCreate.class, OnUpdate.class})
    @NotBlank(message = "Password is required", groups = OnCreate.class)
    private String password;

    @Min(value = 18, message = "Age must be at least 18", groups = {OnCreate.class, OnUpdate.class})
    @NotNull(message = "Age is required", groups = OnCreate.class)
    private Integer age;

    @NotBlank(message = "Phone number is required", groups = OnCreate.class)
    @Size(min = 10, max = 10, message = "Phone number must be exactly 10 digits", groups = {OnCreate.class, OnUpdate.class})
    @Pattern(regexp = "^[0-9]+$", message = "Phone number must contain only digits", groups = {OnCreate.class, OnUpdate.class})
    private String phoneNumber;

    @NotNull(message = "User role is required", groups = {OnCreate.class})
    private UserRole role = UserRole.getDefault();

}