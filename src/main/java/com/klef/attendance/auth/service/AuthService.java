package com.klef.attendance.auth.service;

import com.klef.attendance.auth.dto.LoginRequestDTO;
import com.klef.attendance.auth.dto.LoginResponseDTO;

public interface AuthService
{
    LoginResponseDTO login(LoginRequestDTO request);
}