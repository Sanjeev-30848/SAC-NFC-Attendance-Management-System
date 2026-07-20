package com.klef.attendance.user.dto;

import com.klef.attendance.role.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestDTO
{

    private String fullName;

    private String username;

    private String password;

    private Role role;

}