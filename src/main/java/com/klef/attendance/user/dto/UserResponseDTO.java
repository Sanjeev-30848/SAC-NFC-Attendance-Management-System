package com.klef.attendance.user.dto;

import com.klef.attendance.role.entity.Role;

public class UserResponseDTO
{
    private Long id;
    private String fullName;
    private String username;
    private Role role;

    public UserResponseDTO() {
    }

    public UserResponseDTO(Long id, String fullName, String username, Role role) {
        this.id = id;
        this.fullName = fullName;
        this.username = username;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}