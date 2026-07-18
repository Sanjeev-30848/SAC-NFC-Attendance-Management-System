package com.klef.attendance.auth.service;

import org.springframework.stereotype.Service;

import com.klef.attendance.auth.dto.LoginRequestDTO;
import com.klef.attendance.auth.dto.LoginResponseDTO;

@Service
public class AuthServiceImpl implements AuthService
{

    @Override
    public LoginResponseDTO login(LoginRequestDTO request)
    {
        return null;
    }

}