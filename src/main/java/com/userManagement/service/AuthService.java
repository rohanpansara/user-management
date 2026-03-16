package com.userManagement.service;

import com.userManagement.dto.AuthRequestDTO;
import com.userManagement.dto.AuthResponseDTO;

public interface AuthService {

    AuthResponseDTO login(AuthRequestDTO authRequestDTO);

}
