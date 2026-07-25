package com.klef.attendance.user.dto;

import com.klef.attendance.role.entity.Role;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateUserRequestDTO 
{

    private String fullName;

    private String password;

    private Role role;

}