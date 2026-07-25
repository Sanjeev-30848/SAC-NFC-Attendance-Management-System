package com.klef.attendance.user.service;

import java.util.List;

import com.klef.attendance.user.dto.CreateUserRequestDTO;
import com.klef.attendance.user.dto.UpdateUserRequestDTO;
import com.klef.attendance.user.dto.UserResponseDTO;

public interface UserService 
{

    UserResponseDTO createUser(CreateUserRequestDTO request);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO getUserById(Long id);

    UserResponseDTO updateUser(Long id, UpdateUserRequestDTO request);

    void deleteUser(Long id);

}